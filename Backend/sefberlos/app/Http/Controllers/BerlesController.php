<?php

namespace App\Http\Controllers;

use App\Models\Berles;
use Illuminate\Http\Request;
use Carbon\Carbon;

class BerlesController extends Controller
{
    // GET /api/berlesek
    public function getBerlesek()
    {
        return response()->json(Berles::all());
    }

    // GET /api/berlesek/{id}
    public function getBerles($id)
    {
        $berles = Berles::find($id);

        if (!$berles) {
            return response()->json(['error' => 'Bérlés nem található'], 404);
        }

        return response()->json($berles);
    }

    // POST /api/berlesek
    public function createBerles(Request $request)
    {
        $startDate = Carbon::parse($request->startDate);
        $endDate = Carbon::parse($request->endDate);
        $days = $startDate->diffInDays($endDate);

        // 1. A bérlés kezdőnapja nem lehet korábbi, mint a holnapi nap
        if ($startDate->lt(Carbon::tomorrow())) {
            return response()->json(['error' => 'A bérlés kezdőnapja nem lehet korábbi, mint a holnapi nap'], 400);
        }

        // 2. A bérlés időtartama legalább 3 nap legyen
        if ($days < 3) {
            return response()->json(['error' => 'A bérlés időtartama legalább 3 nap legyen'], 400);
        }

        // 3. A bérlés időtartama legfeljebb 14 nap lehet
        if ($days > 14) {
            return response()->json(['error' => 'A bérlés időtartama legfeljebb 14 nap lehet'], 400);
        }

        // 4. Ugyanazt a séfet az adott időszakban nem lehet többször lefoglalni
        $conflict = Berles::where('chefId', $request->chefId)
            ->where(function ($query) use ($startDate, $endDate) {
                $query->whereBetween('startDate', [$startDate, $endDate])
                    ->orWhereBetween('endDate', [$startDate, $endDate])
                    ->orWhere(function ($q) use ($startDate, $endDate) {
                        $q->where('startDate', '<=', $startDate)
                            ->where('endDate', '>=', $endDate);
                    });
            })
            ->exists();

        if ($conflict) {
            return response()->json(['error' => 'Ugyanazt a séfet az adott időszakban már foglalták'], 400);
        }

        // Adatok mentése
        $berles = Berles::create([
            'uid' => $request->uid,
            'chefId' => $request->chefId,
            'startDate' => $startDate,
            'endDate' => $endDate,
            'dailyRate' => $request->dailyRate,
            'baseFee' => $request->baseFee
        ]);

        return response()->json($berles, 201);
    }

    // DELETE /api/berlesek/{id}
    public function deleteBerles($id)
    {
        $berles = Berles::find($id);

        if (!$berles) {
            return response()->json(['error' => 'Bérlés nem található'], 404);
        }

        $berles->delete();

        return response()->json(['message' => 'Bérlés sikeresen töröltük']);
    }
}
