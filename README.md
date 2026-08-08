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
- 🌤️ **Current Conditions** — Temperature and weather condition details.
- 🌡️ **Feels Like Temperature** — View the real-feel temperature.
- 🔥 **High & Low Temperature** — Daily temperature range.
- 💨 **Wind Speed** — Current wind speed information.
- 💧 **Humidity** — Current humidity percentage.
- ☀️ **UV Index** — Current UV level.
- 🕐 **Hourly Forecast** — View upcoming hourly weather conditions.
- 📅 **Daily Forecast** — View upcoming weather forecasts.
- 🔔 **Push Notifications** — Receive severe weather alerts.
- ⚙️ **Settings** — Customize app preferences.
- 🌡️ **Temperature Unit** — Support for Celsius/Fahrenheit.
- 🌙 **Dark Theme** — Beautiful dark mode interface.
- 📱 **Responsive UI** — Optimized Android user interface.

---

## 🎨 UI & Design

SkyPlus comes with a modern and clean weather dashboard designed for a smooth user experience.

### Design Highlights

- Modern dark UI
- Cyan accent color
- Rounded cards
- Clean typography
- Weather icons
- Easy-to-read information
- Professional settings screen
- Responsive Jetpack Compose UI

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
| **Android SDK** | Android application development |

---

## 🏗️ Architecture

SkyPlus follows the **MVVM (Model-View-ViewModel)** architecture.

```text
┌──────────────────────────┐
│          UI              │
│     Jetpack Compose      │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│       ViewModel          │
│     State Management     │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│       Repository         │
│     Data Management      │
└────────────┬─────────────┘
             │
             ▼
┌──────────────────────────┐
│        REST API          │
│     Weather Service      │
└──────────────────────────┘
