<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Berles extends Model
{
    protected $fillable = [
        'uid',
        'chefId',
        'startDate',
        'endDate',
        'dailyRate',
        'baseFee'
    ];

    protected $casts = [
        'startDate' => 'datetime',
        'endDate' => 'datetime'
    ];

    protected $appends = ['totalPrice'];

    public function getTotalPriceAttribute()
    {
        $days = $this->startDate->diffInDays($this->endDate);
        return $this->baseFee + ($this->dailyRate * $days);
    }
}
