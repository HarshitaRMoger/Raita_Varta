package com.example.raithavarta;

import android.app.Application;

import com.example.raithavarta.data.TipRepository;

public class RaithaVartaApp extends Application {
    private TipRepository repository;

    @Override
    public void onCreate() {
        super.onCreate();
        repository = new TipRepository(this);
        repository.seedIfNeeded();
    }

    public TipRepository getRepository() {
        return repository;
    }
}
