<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;
use Carbon\Carbon;

class Berles extends Model
{
    protected $table = 'berlesek';

    protected $fillable = [
        'uid',
        'chef_id',
        'start_date',
        'end_date',
        'daily_rate',
        'base_fee'
    ];

    protected $appends = ['total_price'];

    public function getTotalPriceAttribute()
    {
        $days = Carbon::parse($this->start_date)
            ->diffInDays(Carbon::parse($this->end_date));

        return ($days * $this->daily_rate) + $this->base_fee;
    }
}