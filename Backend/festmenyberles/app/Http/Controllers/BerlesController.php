<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Berles;
use Carbon\Carbon;


class BerlesController extends Controller
{
    public function getBerlesek() {
        return response ()->json(Berles::all());
    }

    public function getBerlesById($id) {
         $berles = Berles::find($id);

    if (!$berles) {
        return response()->json([
            'message' => 'A bérlés nem található.'
        ], 404);
    }
    return response()->json($berles);
    }

    public function addBerles(Request $request)
{
    $request->validate([
        'uid' => 'required|integer',
        'painting_id' => 'required|integer',
        'start_date' => 'required|date',
        'end_date' => 'required|date',
        'daily_price' => 'required|integer'
    ]);

    $start = Carbon::parse($request->start_date);
    $end = Carbon::parse($request->end_date);

    // 1. holnaptól
    if ($start->lt(Carbon::tomorrow())) {
        return response()->json([
            'message' => 'A bérlés csak holnaptól indulhat.'
        ], 400);
    }

    $days = $start->diffInDays($end);

    // 2. minimum 3 nap
    if ($days < 3) {
        return response()->json([
            'message' => 'Minimum 3 napos bérlés szükséges.'
        ], 400);
    }

    if ($days > 90) {
        return response()->json([
            'message' => 'Maximum 90 napos bérlés engedélyezett.'
        ], 400);
    }

    // 4. átfedés
    $overlap = Berles::where('painting_id', $request->painting_id)
        ->where(function ($query) use ($start, $end) {
            $query->whereBetween('start_date', [$start, $end])
                ->orWhereBetween('end_date', [$start, $end]);
        })
        ->exists();

    if ($overlap) {
        return response()->json([
            'message' => 'A festmény már foglalt ebben az időszakban.'
        ], 400);
    }

    $berles = Berles::create($request->all());

    return response()->json($berles, 201);
}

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
