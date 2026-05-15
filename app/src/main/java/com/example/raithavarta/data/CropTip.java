package com.example.raithavarta.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "crop_tips")
public class CropTip {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String crop;
    public String district;
    public String titleKannada;
    public String actionKannada;
    public String scienceNote;
    public String imageName;
    public String successFarmer;
    public String successStory;
    public boolean urgent;

    public CropTip(String crop, String district, String titleKannada, String actionKannada,
                   String scienceNote, String imageName, String successFarmer,
                   String successStory, boolean urgent) {
        this.crop = crop;
        this.district = district;
        this.titleKannada = titleKannada;
        this.actionKannada = actionKannada;
        this.scienceNote = scienceNote;
        this.imageName = imageName;
        this.successFarmer = successFarmer;
        this.successStory = successStory;
        this.urgent = urgent;
    }
}
