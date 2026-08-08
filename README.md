from pathlib import Path
import pypandoc
import shutil

readme_text = """# ☁️ SkyPlus — Weather App

<p align="center">
  <strong>A modern, fast and beautiful Android weather application</strong><br>
  Real-time weather information with a clean dark UI and smooth user experience.
</p>

<p align="center">
  <img src="screenshots/skyplus-weather.png" alt="SkyPlus Weather App" width="320">
</p>

---

## ✨ Features

- 🌡️ **Real-Time Weather** — View current temperature and weather conditions.
- 📍 **Location Search** — Search weather by city/location.
- 🌤️ **Weather Overview** — Temperature, feels-like temperature, high & low.
- 💨 **Wind Information** — Current wind speed.
- 💧 **Humidity** — Current humidity percentage.
- ☀️ **UV Index** — UV level information.
- 🕐 **Hourly Forecast** — Check upcoming hourly weather conditions.
- 📅 **Daily Forecast** — View upcoming days with high/low temperatures.
- 🔔 **Weather Notifications** — Receive important weather alerts.
- ⚙️ **Settings** — Customize temperature unit, notifications and appearance.
- 🌙 **Dark Theme** — Professional dark interface with modern cyan accents.
- 📱 **Responsive UI** — Designed for a smooth Android experience.

## 🎨 UI Highlights

SkyPlus focuses on a clean and professional weather experience:

- Modern dark-mode interface
- Minimal card-based design
- Cyan accent color
- Clear weather icons
- Easy-to-read temperature information
- Smooth and intuitive navigation

## 🛠️ Tech Stack

- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **MVVM Architecture**
- **Coroutines**
- **REST API**
- **Android SDK**

## 📱 Screenshots

| Weather Dashboard | Settings |
|---|---|
| <img src="screenshots/skyplus-weather.png" width="280"> | <img src="screenshots/skyplus-settings.png" width="280"> |

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
