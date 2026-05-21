<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    /**
     * Run the migrations.
     */
    public function up(): void
    {
//         id int Egyedi azonosító (kulcs)
// uid int A bérlő felhasználó azonosítója
// chefId int A bérelt séf azonosítója
// startDate DateTime A bérlés kezdőnapja
// endDate DateTime A bérlés zárónapja
// dailyRate int A napi bérleti díj (euróban)
// baseFee int A bérlés alapdíja (euróban)

        Schema::create('berlesek', function (Blueprint $table) {
            $table->id();
            $table->integer('uid');
            $table->integer('chef_id');
            $table->dateTime('start_date');
            $table->dateTime('end_date');
            $table->integer('daily_rate');
            $table->integer('base_fee');
            $table->timestamps();
        });
    }

    /**
     * Reverse the migrations.
     */
    public function down(): void
    {
        //
    }
};
