<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\BerlesController;

// Route::get('/user', function (Request $request) {
//     return $request->user();
// })->middleware('auth:sanctum');

Route::get('/berlesek', [BerlesController::class , 'getBerlesek'] );
Route::get('/berles/{id}', [BerlesController::class , 'getBerlesById'] );
Route::post('/addBerles', [BerlesController::class , 'addBerles'] );
Route::delete('/berles/{id}', [BerlesController::class , 'destroy'] );




