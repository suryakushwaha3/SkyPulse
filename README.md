 # ☁️ SkyPlus

<p align="center">
  <img src="https://raw.githubusercontent.com/suryakushwaha3/SkyPulse/76a7730ee38f64d7fc90d53c5188182b6bf822f1/Screenshot_20260808_195825.png" width="280" alt="SkyPlus Weather App">
</p>

<h3 align="center">🌤️ Modern Weather Application for Android</h3>

<p align="center">
  A clean, modern and professional weather application built with Kotlin and Jetpack Compose.
</p>

---

## ✨ Features

- 🌡️ **Real-Time Weather** — Get current weather information.
- 📍 **Location Search** — Search weather by city or location.
- 🌤️ **Current Conditions** — View current weather conditions.
- 🌡️ **Feels Like Temperature** — View apparent temperature.
- 🔥 **High & Low Temperature** — View daily temperature range.
- 💨 **Wind Information** — View current wind conditions.
- 💧 **Humidity** — View humidity information.
- ☀️ **UV Index** — View UV information.
- 🕐 **Hourly Forecast** — Check upcoming hourly weather.
- 📅 **Daily Forecast** — View upcoming daily forecasts.
- 🌅 **Sunrise & Sunset** — View sunrise and sunset times.
- 🔔 **Weather Alerts** — Support for weather notifications.
- ⚙️ **Settings** — Customize application preferences.
- 🌡️ **Temperature Units** — Support for temperature units.
- 🌙 **Dark Theme** — Modern dark user interface.
- 📱 **Responsive UI** — Built with Jetpack Compose.

---

## 🎨 UI & Design

SkyPlus provides a clean and modern weather experience with a professional dark interface.

### Design Highlights

- 🌑 Modern dark UI
- 🔵 Cyan accent color
- 🔲 Rounded cards
- ✨ Clean typography
- 🌤️ Weather icons
- 📊 Organized weather information
- ⚙️ Professional settings screen
- 📱 Responsive Jetpack Compose UI

---

## 📱 Screenshots

### 🌤️ Weather Dashboard

<p align="center">
  <img
    src="https://raw.githubusercontent.com/suryakushwaha3/SkyPulse/76a7730ee38f64d7fc90d53c5188182b6bf822f1/Screenshot_20260808_195825.png"
    width="280"
    alt="SkyPlus Weather Dashboard"
  />
</p>

### ⚙️ Settings

<p align="center">
  <img
    src="https://raw.githubusercontent.com/suryakushwaha3/SkyPulse/76a7730ee38f64d7fc90d53c5188182b6bf822f1/Screenshot_20260808_200006.png"
    width="280"
    alt="SkyPlus Settings"
  />
</p>

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Modern Android UI |
| **Material 3** | UI components and design |
| **MVVM** | Application architecture |
| **Coroutines** | Asynchronous programming |
| **REST API** | Weather data |
| **Android SDK** | Android development |

---

## 🏗️ Architecture

SkyPlus follows the **MVVM (Model-View-ViewModel)** architecture.

```text
┌──────────────────────────┐
│           UI             │
│     Jetpack Compose      │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│        ViewModel         │
│     State Management     │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│       Repository         │
│      Data Management     │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│        REST API          │
│      Weather Data        │
└──────────────────────────┘
```

---

## 📂 Project Structure

```text
SkyPlus/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/
│           │       └── example/
│           │
│           └── res/
│
├── screenshots/
│
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/suryakushwaha3/SkyPulse.git
```

### 2. Open the Project

Open the cloned project using **Android Studio**.

### 3. Weather API

SkyPlus uses the **Open-Meteo API** to fetch weather information.

**API Endpoint:**

https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&daily=weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset&hourly=temperature_2m,weather_code&current=temperature_2m,apparent_temperature,weather_code

The API provides:

- 🌡️ Current temperature
- 🌡️ Feels-like temperature
- 🌤️ Current weather condition
- 🕐 Hourly temperature
- 🌦️ Hourly weather conditions
- 📅 Daily maximum temperature
- 📅 Daily minimum temperature
- 🌅 Sunrise time
- 🌇 Sunset time

**API Provider:** [Open-Meteo](https://open-meteo.com/)

> Open-Meteo is used as the weather data provider for SkyPlus.

### 4. Build the Project

Sync Gradle and build the project:

```text
Build → Make Project
```

### 5. Run the Application

Connect an Android device or start an Android Emulator and run the application.

---

## 🔐 Security

SkyPlus uses the Open-Meteo API, which does not require a private API key for the basic forecast endpoint.

If additional services requiring API keys are added in the future, sensitive credentials should **never** be committed to GitHub.

Recommended options:

```text
local.properties
BuildConfig
Environment Variables
Secret Manager
```

---

## 🌟 Future Improvements

- 📍 Automatic GPS-based location detection
- 🗺️ Interactive weather maps
- 📊 Weather charts
- 🌧️ Detailed precipitation forecast
- 🌬️ Detailed wind information
- 🌅 Sunrise & sunset information
- 🌍 Multiple weather providers
- 🔔 Advanced weather alerts
- 📱 Home screen weather widget

---

## 📌 Project Goals

The main goal of SkyPlus is to provide a **simple, fast and visually attractive weather experience** while demonstrating modern Android development practices.

---

## 👨‍💻 Developer

**Mantoo Kushwaha**

Android Developer

### 💻 Technologies

```text
Kotlin
Jetpack Compose
Material 3
MVVM
Coroutines
REST APIs
Android SDK
```

---

## ⭐ Support

If you like this project, consider giving it a ⭐ on GitHub.

---

<p align="center">

### ☁️ SkyPlus

**Simple • Fast • Modern • Beautiful**

Made with ❤️ using **Kotlin & Jetpack Compose**

</p>
