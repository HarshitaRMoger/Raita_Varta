package com.example.raithavarta.domain;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.example.raithavarta.data.CropTip;

import org.junit.Test;

public class AdvisoryCompressorTest {
    @Test
    public void compressMarksHighRiskAdvisoryAsUrgent() {
        WeeklyAdvisory advisory = new WeeklyAdvisory(
                "Paddy",
                "ಭತ್ತ",
                "Mandya",
                "ಎಲೆ ಮಡಚುವ ಹುಳು",
                "ಬೆಳಿಗ್ಗೆ ಹೊಲ ಪರಿಶೀಲಿಸಿ.",
                "ಗಾಳಿ ಕಡಿಮೆ ಇರುವ ಸಮಯದಲ್ಲಿ ಸಿಂಪಡಿಸಿ.",
                "paddy_tip",
                "ಶಿವಣ್ಣ",
                "ಸಮಯಕ್ಕೆ ಕ್ರಮ ತೆಗೆದುಕೊಂಡರು.",
                5);

        CropTip tip = new AdvisoryCompressor().compress(advisory);

        assertEquals("Paddy", tip.crop);
        assertEquals("Mandya", tip.district);
        assertTrue(tip.urgent);
        assertTrue(tip.actionKannada.contains("ಬೆಳಿಗ್ಗೆ"));
    }
}
