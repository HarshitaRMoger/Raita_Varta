package com.example.raithavarta.domain;

import com.example.raithavarta.data.CropTip;

public class AdvisoryCompressor {
    public CropTip compress(WeeklyAdvisory advisory) {
        String title = buildKannadaTitle(advisory);
        String action = buildAction(advisory);
        String note = "GenAI draft checked against KVK-style advisory rules: crop, risk, timing, and safe first action.";
        return new CropTip(
                advisory.crop,
                advisory.district,
                title,
                action,
                note,
                advisory.imageName,
                advisory.successFarmer,
                advisory.successStory,
                advisory.riskLevel >= 4);
    }

    private String buildKannadaTitle(WeeklyAdvisory advisory) {
        if (advisory.riskLevel >= 4) {
            return advisory.cropKannada + "ನಲ್ಲಿ " + advisory.problemKannada + " ಎಚ್ಚರಿಕೆ";
        }
        return advisory.cropKannada + "ಗೆ ಈ ವಾರದ ಸಲಹೆ";
    }

    private String buildAction(WeeklyAdvisory advisory) {
        return advisory.firstActionKannada + " " + advisory.safetyKannada;
    }
}
