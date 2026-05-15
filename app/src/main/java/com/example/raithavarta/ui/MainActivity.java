package com.example.raithavarta.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.raithavarta.R;
import com.example.raithavarta.RaithaVartaApp;
import com.example.raithavarta.data.CropTip;
import com.example.raithavarta.data.TipRepository;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TipRepository repository;
    private TipCardAdapter adapter;
    private TextView cardCounter;
    private ViewPager2 tipPager;
    private String selectedCrop = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = ((RaithaVartaApp) getApplication()).getRepository();
        tipPager = findViewById(R.id.tipPager);
        cardCounter = findViewById(R.id.cardCounter);
        Button askExpertButton = findViewById(R.id.askExpertButton);

        setupCropFilters();
        setupPager();
        loadTips();

        askExpertButton.setOnClickListener(view ->
                startActivity(new Intent(this, AskExpertActivity.class)));
    }

    private void setupCropFilters() {
        ChipGroup cropChips = findViewById(R.id.cropChips);
        for (String crop : repository.cropFilters()) {
            Chip chip = new Chip(this);
            chip.setText(crop);
            chip.setCheckable(true);
            chip.setTextSize(16);
            chip.setMinHeight(getResources().getDimensionPixelSize(R.dimen.filter_chip_height));
            chip.setId(View.generateViewId());
            chip.setOnCheckedChangeListener((button, isChecked) -> {
                if (isChecked) {
                    selectedCrop = crop;
                    loadTips();
                }
            });
            cropChips.addView(chip);
            if ("All".equals(crop)) {
                chip.setChecked(true);
            }
        }
    }

    private void setupPager() {
        adapter = new TipCardAdapter(this);
        tipPager.setAdapter(adapter);
        tipPager.setOffscreenPageLimit(2);
        tipPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateCounter(position);
            }
        });
    }

    private void loadTips() {
        List<CropTip> tips = repository.getTips(selectedCrop);
        adapter.submitTips(tips);
        tipPager.setCurrentItem(0, false);
        updateCounter(0);
    }

    private void updateCounter(int position) {
        int total = adapter.getItemCount();
        if (total == 0) {
            cardCounter.setText(R.string.no_tips);
        } else {
            cardCounter.setText(getString(R.string.card_counter, position + 1, total));
        }
    }
}
