# 📱 Crypto — Android App

A native Android application for tracking cryptocurrencies, built as a university project at Algebra University (Software Engineering). Built with Kotlin, following MVVM architecture and Android best practices.

## 📸 Overview

A multi-screen Android app with local SQLite storage, background workers, REST API integration, notifications and runtime permissions.

---

## ✨ Features

- 📊 **RecyclerView + CardView** — smooth, scalable list of cryptocurrencies
- 🔐 **Login & Registration** — secured with SharedPreferences
- 💾 **SQLite database** — full CRUD via SQLiteOpenHelper + ContentProvider
- 🔄 **Background sync** — WorkManager fetches latest crypto data in background
- 📡 **REST API** — async data download (JSON) via Handler/Looper
- 🔔 **Notifications** — BroadcastReceiver + NotificationManager + PendingIntent
- ⏰ **Alarms** — AlarmManager with PendingIntent
- 🌐 **Connectivity check** — ConnectivityManager before network calls
- 🧭 **Navigation Drawer** — Material Design navigation with Fragments
- 💫 **Splash screen** — animated entry screen
- 🌍 **Multi-language** — localization support
- 🔒 **Runtime permissions** — proper permission handling at runtime

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Android Jetpack, Material Design |
| Components | Activity, Fragment, RecyclerView, ViewPager |
| Architecture | MVVM, Single Responsibility, Separation of Concerns |
| Database | SQLite (SQLiteOpenHelper + ContentProvider) |
| Storage | SharedPreferences |
| Background | WorkManager, BroadcastReceiver |
| Networking | HttpURLConnection, Handler, Looper |
| Security | PendingIntent, ConnectivityManager, ProGuard obfuscation |
| IDE | Android Studio |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest)
- Android SDK 26+
- Physical device or emulator (API 26+)

### Run
1. Clone the repo:
   ```bash
   git clone https://github.com/musamahd/crypto-app.git
   ```
2. Open project in Android Studio
3. Let Gradle sync finish
4. Run on emulator or physical device (`Shift+F10`)

---

## 📁 Project Structure

```
Crypto/
├── app/
│   ├── src/main/
│   │   ├── java/hr/algebra/crypto/
│   │   │   ├── activities/
│   │   │   ├── fragments/
│   │   │   ├── adapters/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── workers/
│   │   │   └── receivers/
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle
└── build.gradle
```

---

## 🎓 Course

Mobile Application Development — Algebra University, Zagreb (2024/2025)
