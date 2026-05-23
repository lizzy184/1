# WeatherNow

A clean, modern Android weather application built with Kotlin and MVVM architecture.

## Features

- Search for weather forecasts by city name
- 5-day forecast displayed in a scrollable list
- Material Design 3 UI with responsive layouts
- Offline-ready architecture with repository pattern
- Coroutines and LiveData for reactive UI updates

## Tech Stack

- **Language:** Kotlin
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI:** XML layouts with Material Design 3, ViewBinding, RecyclerView
- **Networking:** Retrofit 2 + Gson for RESTful API integration
- **Concurrency:** Kotlin Coroutines with ViewModelScope
- **API:** OpenWeatherMap 5-day forecast endpoint

## Screenshots

*(Add screenshots here after running the app)*

## Setup

1. Clone this repository
2. Open in Android Studio
3. Get a free API key from [OpenWeatherMap](https://openweathermap.org/api)
4. Replace `YOUR_API_KEY` in `WeatherRepository.kt`
5. Build and run on an emulator or physical device

## Architecture Overview

```
MainActivity (UI) → WeatherViewModel (State) → WeatherRepository (Data) → Retrofit (API)
```

- **ViewModel** exposes LiveData for the UI to observe
- **Repository** handles data logic and API calls
- **RetrofitClient** manages the single API instance
