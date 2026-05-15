package com.example.raithavarta.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CropTipDao {
    @Query("SELECT * FROM crop_tips ORDER BY urgent DESC, id ASC")
    List<CropTip> getAllTips();

    @Query("SELECT * FROM crop_tips WHERE crop = :crop ORDER BY urgent DESC, id ASC")
    List<CropTip> getTipsForCrop(String crop);

    @Query("SELECT COUNT(*) FROM crop_tips")
    int countTips();

    @Insert
    void insertAll(List<CropTip> tips);
}
