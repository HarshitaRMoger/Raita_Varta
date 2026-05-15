package com.example.raithavarta.domain;

public class WeeklyAdvisory {
    public final String crop;
    public final String cropKannada;
    public final String district;
    public final String problemKannada;
    public final String firstActionKannada;
    public final String safetyKannada;
    public final String imageName;
    public final String successFarmer;
    public final String successStory;
    public final int riskLevel;

    public WeeklyAdvisory(String crop, String cropKannada, String district, String problemKannada,
                          String firstActionKannada, String safetyKannada, String imageName,
                          String successFarmer, String successStory, int riskLevel) {
        this.crop = crop;
        this.cropKannada = cropKannada;
        this.district = district;
        this.problemKannada = problemKannada;
        this.firstActionKannada = firstActionKannada;
        this.safetyKannada = safetyKannada;
        this.imageName = imageName;
        this.successFarmer = successFarmer;
        this.successStory = successStory;
        this.riskLevel = riskLevel;
    }
}
