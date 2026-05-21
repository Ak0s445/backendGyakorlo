<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Berles;
use Carbon\Carbon;

class BerlesController extends Controller
{
    // GET /api/berlesek
    public function getBerlesek()
    {
        return response()->json(Berles::all());
    }

    // GET /api/berlesek/{id}
    public function getBerlesById($id)
    {
        $berles = Berles::find($id);

        if (!$berles) {
            return response()->json([
                'message' => 'A bérlés nem található.'
            ], 404);
        }

        return response()->json($berles);
    }

    // POST /api/berlesek
    public function addBerles(Request $request)
    {
        $request->validate([
            'uid' => 'required|integer',
            'chef_id' => 'required|integer',
            'start_date' => 'required|date',
            'end_date' => 'required|date',
            'daily_rate' => 'required|integer',
            'base_fee' => 'required|integer'
        ]);

        $start = Carbon::parse($request->start_date);
        $end = Carbon::parse($request->end_date);

        // 1. Holnapi naptól
        if ($start->lt(Carbon::tomorrow())) {
            return response()->json([
                'message' => 'A bérlés csak holnaptól indulhat.'
            ], 400);
        }

        $days = $start->diffInDays($end);

        // 2. Minimum 3 nap
        if ($days < 3) {
            return response()->json([
                'message' => 'Minimum 3 napos bérlés szükséges.'
            ], 400);
        }

        // 3. Maximum 14 nap
        if ($days > 14) {
            return response()->json([
                'message' => 'Maximum 14 napos bérlés engedélyezett.'
            ], 400);
        }

        // 4. Átfedés vizsgálata
        $overlap = Berles::where('chef_id', $request->chef_id)
            ->where(function ($query) use ($start, $end) {
                $query->whereBetween('start_date', [$start, $end])
                    ->orWhereBetween('end_date', [$start, $end]);
            })
            ->exists();

        if ($overlap) {
            return response()->json([
                'message' => 'A séf már foglalt ebben az időszakban.'
            ], 400);
        }

        $berles = Berles::create($request->all());

        return response()->json($berles, 201);
    }

    // DELETE /api/berlesek/{id}
    public function destroy($id)
    {
        $berles = Berles::find($id);

        if (!$berles) {
            return response()->json([
                'message' => 'A bérlés nem található.'
            ], 404);
        }

        $berles->delete();

        return response()->json([
            'message' => 'Sikeres törlés.'
        ]);
    }
}