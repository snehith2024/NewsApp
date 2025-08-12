# NewsApp

A modern Android news application built with Kotlin, XML layouts, Data Binding, and Retrofit.

## Features

- Display top headlines from NewsAPI
- Swipe to refresh functionality
- News article details view
- Image loading with Glide
- Modern Material Design UI

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/newsapp/
│   │   ├── model/
│   │   │   └── Article.kt (Data classes for news articles)
│   │   ├── network/
│   │   │   ├── ApiClient.kt (Retrofit client setup)
│   │   │   └── NewsApiService.kt (API interface)
│   │   └── ui/
│   │       ├── MainActivity.kt (Main activity with RecyclerView)
│   │       ├── NewsAdapter.kt (RecyclerView adapter)
│   │       └── NewsDetailActivity.kt (Article detail view)
│   ├── res/layout/
│   │   ├── activity_main.xml (Main activity layout)
│   │   ├── item_news.xml (News item layout)
│   │   └── activity_detail.xml (Detail activity layout)
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## Setup Instructions

### 1. Get NewsAPI Key
- Visit [NewsAPI](https://newsapi.org/) and sign up for a free API key
- Replace `REPLACE_WITH_API_KEY` in `ApiClient.kt` with your actual API key

### 2. Build and Run
- Open the project in Android Studio
- Sync Gradle files
- Build and run the project on an emulator or device

## Dependencies

- **Kotlin**: 1.9.0
- **AndroidX Core**: 1.10.1
- **AppCompat**: 1.6.1
- **Material Design**: 1.9.0
- **Retrofit**: 2.9.0 (Network requests)
- **Glide**: 4.16.0 (Image loading)
- **Coroutines**: 1.7.1 (Async operations)
- **Data Binding**: Enabled for modern UI binding

## API Endpoints

The app uses the NewsAPI v2 endpoint:
- `GET /v2/top-headlines` - Fetches top headlines for India

## Architecture

- **Model**: Data classes for API responses
- **Network**: Retrofit service for API calls
- **UI**: Activities with Data Binding
- **Adapter**: RecyclerView adapter for news list

## Notes

- Internet permission is required
- Minimum SDK: 21 (Android 5.0)
- Target SDK: 34 (Android 14)
- Uses Data Binding for efficient UI updates
- Implements Parcelable for data passing between activities 