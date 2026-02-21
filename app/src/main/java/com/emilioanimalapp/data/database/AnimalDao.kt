package com.emilioanimalapp.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Query
import com.emilioanimalapp.data.model.Animal

@Dao
interface AnimalDao
{
    @Query("Select * From animals Order By name Asc")
    fun getAllAnimals(): LiveData<List<Animal>>


}