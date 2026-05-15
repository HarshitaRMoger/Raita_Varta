package com.example.raithavarta.data;

import android.content.Context;

import com.example.raithavarta.domain.AdvisoryCompressor;
import com.example.raithavarta.domain.WeeklyAdvisory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TipRepository {
    private final CropTipDao tipDao;

    public TipRepository(Context context) {
        tipDao = RaithaDatabase.getInstance(context).cropTipDao();
    }

    public void seedIfNeeded() {
        if (tipDao.countTips() > 0) {
            return;
        }
        tipDao.insertAll(defaultTips());
    }

    public List<CropTip> getTips(String crop) {
        if ("All".equals(crop)) {
            return tipDao.getAllTips();
        }
        return tipDao.getTipsForCrop(crop);
    }

    public List<String> cropFilters() {
        return Arrays.asList("All", "Paddy", "Areca nut", "Coconut", "Tomato");
    }

    private List<CropTip> defaultTips() {
        AdvisoryCompressor compressor = new AdvisoryCompressor();
        List<CropTip> tips = new ArrayList<>();
        tips.add(compressor.compress(new WeeklyAdvisory(
                "Paddy",
                "ಭತ್ತ",
                "Mandya",
                "ಎಲೆ ಮಡಚುವ ಹುಳು",
                "ಬೆಳಿಗ್ಗೆ ಹೊಲದಲ್ಲಿ 10 ಗುಡ್ಡೆ ಪರಿಶೀಲಿಸಿ. ಎಲೆ ಮಡಚಿದ ಗುರುತು ಕಂಡರೆ ತಜ್ಞರ ಸಲಹೆಯಂತೆ ನೀಂ ಆಧಾರಿತ ದ್ರಾವಣ ಸಿಂಪಡಿಸಿ.",
                "ಗಾಳಿ ಕಡಿಮೆ ಇರುವ ಸಮಯದಲ್ಲಿ ಮಾತ್ರ ಸಿಂಪಡಿಸಿ.",
                "paddy_tip",
                "ಮಂಡ್ಯದ ಶಿವಣ್ಣ",
                "ಸಮಯಕ್ಕೆ ಪರಿಶೀಲನೆ ಮಾಡಿದರಿಂದ ಕೀಟ ಹಾನಿ ಕಡಿಮೆಯಾಗಿ ಬೆಳೆಯ ಬಣ್ಣ ಸುಧಾರಿಸಿತು.",
                5)));
        tips.add(compressor.compress(new WeeklyAdvisory(
                "Areca nut",
                "ಅಡಿಕೆ",
                "Shivamogga",
                "ಕೊಳೆ ರೋಗ",
                "ಮಳೆ ನಂತರ ತೋಟದ ನೀರು ನಿಲ್ಲದಂತೆ ಕಾಲುವೆ ತೆರೆಯಿರಿ. ರೋಗ ಕಂಡ ಗಿಡದ ಭಾಗವನ್ನು ಬೇರ್ಪಡಿಸಿ ಸುರಕ್ಷಿತವಾಗಿ ವಿಲೇವಾರಿ ಮಾಡಿ.",
                "ರಾಸಾಯನಿಕ ಬಳಕೆ ಬೇಕಾದರೆ ಸ್ಥಳೀಯ ತಜ್ಞರ ಪ್ರಮಾಣ ಪಾಲಿಸಿ.",
                "areca_tip",
                "ತೀರ್ಥಹಳ್ಳಿಯ ಲತಾ",
                "ನೀರಿನ ಹರಿವು ಸರಿಪಡಿಸಿದ ನಂತರ ಹೊಸ ಕೊಳೆ ಪ್ರಕರಣಗಳು ಗಣನೀಯವಾಗಿ ಕಡಿಮೆಯಾದವು.",
                5)));
        tips.add(compressor.compress(new WeeklyAdvisory(
                "Coconut",
                "ತೆಂಗು",
                "Udupi",
                "ಕೆಂಪು ಹುಳು",
                "ಕಾಂಡದ ರಂಧ್ರ, ದುರ್ವಾಸನೆ ಅಥವಾ ಒಣಗಿದ ಗರಿಗಳು ಕಂಡರೆ ತಕ್ಷಣ ಗುರುತು ಹಾಕಿ. ಸಮೀಪದ ಕೃಷಿ ಅಧಿಕಾರಿಗೆ ಫೋಟೋ ಕಳುಹಿಸಿ ಸಲಹೆ ಪಡೆಯಿರಿ.",
                "ಕಾಂಡಕ್ಕೆ ಗಾಯವಾಗದಂತೆ ಪರಿಶೀಲನೆ ಮಾಡಿ.",
                "coconut_tip",
                "ಕುಂದಾಪುರದ ಜೋಸೆಫ್",
                "ಮೂರು ಮರಗಳನ್ನು ಬೇಗ ಗುರುತಿಸಿ ಚಿಕಿತ್ಸೆ ಕೊಟ್ಟರಿಂದ ತೋಟ ಉಳಿಯಿತು.",
                3)));
        tips.add(compressor.compress(new WeeklyAdvisory(
                "Tomato",
                "ಟೊಮೇಟೊ",
                "Kolar",
                "ಬಿಳಿ ಈ",
                "ಪ್ರತಿ ಎಕರೆಗೆ 8 ರಿಂದ 10 ಹಳದಿ ಅಂಟು ಬಲೆ ಹಾಕಿ. ಎಲೆ ಕೆಳಭಾಗದಲ್ಲಿ ಬಿಳಿ ಈ ಕಂಡರೆ ಬಲೆ ಸಂಖ್ಯೆಯನ್ನು ಹೆಚ್ಚಿಸಿ.",
                "ಮಕ್ಕಳು ಮತ್ತು ಪಶುಗಳಿಂದ ಬಲೆಗಳನ್ನು ದೂರ ಇರಿಸಿ.",
                "tomato_tip",
                "ಕೋಲಾರದ ಫರೀದಾ",
                "ಬಲೆ ಬಳಕೆಯಿಂದ ರೋಗ ಹರಡುವ ಕೀಟದ ಒತ್ತಡ ಕಡಿಮೆಯಾಯಿತು.",
                3)));
        tips.add(compressor.compress(new WeeklyAdvisory(
                "Paddy",
                "ಭತ್ತ",
                "Raichur",
                "ಕಳೆ",
                "ನಾಟಿ ಮಾಡಿದ 18 ರಿಂದ 22 ದಿನಗಳೊಳಗೆ ಮೊದಲ ಕಳೆ ತೆಗೆಯಿರಿ. ಮಣ್ಣಿನಲ್ಲಿ ತೇವವಿದ್ದಾಗ ಕೆಲಸ ಮಾಡಿದರೆ ಬೇರುಗಳಿಗೆ ಕಡಿಮೆ ಹಾನಿ.",
                "ಹೊಲದ ನೀರಿನ ಮಟ್ಟವನ್ನು ಮೊದಲು ಕಡಿಮೆ ಮಾಡಿ.",
                "paddy_tip",
                "ರಾಯಚೂರಿನ ಮಲ್ಲಮ್ಮ",
                "ಸಮಯಕ್ಕೆ ಕಳೆ ತೆಗೆಯುವುದರಿಂದ ಹೊಲ ಸಮವಾಗಿ ಬೆಳೆದಿತು.",
                2)));
        return tips;
    }
}
