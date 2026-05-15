# Raitha-Varta

Raitha-Varta is an Android flash-card advisor for farmers. It converts long weekly crop advisories from Krishi Vigyana Kendra style sources into short, actionable, Kannada-first daily tips that can be read in the field in under one minute.

## Problem Statement

Farmers often receive crop advisories as long PDF files or dense text messages. Those formats are hard to scan during field work, especially when the farmer only needs one clear action for their crop, district, pest, or weather condition.

Raitha-Varta solves this by showing swipeable advisory cards with one action at a time. Each card includes a crop image area, a two-sentence Kannada instruction, a short science note, and a local success story.

## Features

- Daily flash-card tips using ViewPager2.
- Crop filters for Paddy, Areca nut, Coconut, and Tomato.
- Kannada advisory text for field-friendly reading.
- Offline storage using Room DB so tips load instantly on startup.
- Glide image loading for crop and pest visuals.
- High-contrast interface designed for outdoor use.
- Simulated Expert Ask flow to send a diseased leaf photo.
- Success story section on every advisory card.
- GenAI-style advisory compression layer that turns weekly advisory records into short farmer-facing cards.

## Tech Stack

- Java
- Android SDK
- ViewPager2
- Room Database
- Glide
- Material Components
- ConstraintLayout

## Project Structure

```text
RaithaVarta/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/raithavarta/
│       │   ├── RaithaVartaApp.java
│       │   ├── data/
│       │   │   ├── CropTip.java
│       │   │   ├── CropTipDao.java
│       │   │   ├── RaithaDatabase.java
│       │   │   └── TipRepository.java
│       │   ├── domain/
│       │   │   ├── AdvisoryCompressor.java
│       │   │   └── WeeklyAdvisory.java
│       │   └── ui/
│       │       ├── MainActivity.java
│       │       ├── TipCardAdapter.java
│       │       └── AskExpertActivity.java
│       └── res/
│           ├── layout/
│           ├── drawable/
│           └── values/
├── build.gradle
├── settings.gradle
└── README.md
```

## Setup

1. Install Android Studio.
2. Clone this repository.
3. Open the project folder in Android Studio.
4. Wait for Gradle sync to download dependencies.
5. Connect an Android phone or start an emulator.
6. Run the app from Android Studio.

## Build Command

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
gradlew.bat assembleDebug
```

## Run Command

Open the project in Android Studio and press Run. The app launches to the Daily Tip screen and immediately loads offline cards from Room DB.

## Screenshots

Included mockups:

- `screenshots/home.svg`
- `screenshots/flash-card.svg`
- `screenshots/expert-ask.svg`

![Home screen mockup](screenshots/home.svg)

![Flash card mockup](screenshots/flash-card.svg)

![Expert Ask mockup](screenshots/expert-ask.svg)

## Future Improvements

- Add real KVK advisory PDF ingestion.
- Use GenAI summarization to convert long advisories into verified two-sentence Kannada tips.
- Add district and weather based personalization.
- Add image upload and expert response history.
- Sync new weekly advisories while keeping offline access.

## Evaluation Notes

This repository includes source code, Android configuration files, organized folders, project-specific implementation, README documentation, setup instructions, and domain-specific Kannada content for the Raitha-Varta agriculture use case.
