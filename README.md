# Pizza Delivery App - Android Jetpack Compose

A modern, high-performance pizza ordering application built with **Jetpack Compose** and **Clean Architecture**. This project showcases advanced UI animations, real-time data processing, and premium user interaction patterns.

## 🚀 Features

### 1. Animated Splash Screen
- **Progressive Assembly**: A unique 9-frame animation showing a pizza being progressively "assembled" from slices.
- **Background Synchronization**: Data is fetched from the API in parallel with the animation. The app transitions only when both the animation finishes and data is ready.

### 2. Interactive Pizza Catalogue
- **Carousel Navigation**: A smooth mechanism to browse available pizzas by clicking on preview images on the screen's edges.
- **Dynamic Size Selection**: Switch between S, M, and L variants with visual feedback—the pizza image dynamically scales and animates its size.
- **Real-time Pricing**: Prices are mapped per size from the API. Total price (Quantity × Unit Price) updates instantly as the user interacts with controls.

### 3. Detailed Ingredient Inspection
- **Pinch-to-Zoom & Pan**: A dedicated full-screen mode allowing users to inspect high-resolution pizza ingredients using standard gestures.
- **Edge-to-Edge Experience**: True full-screen immersion with transparent status and navigation bars.

### 4. Advanced Technical Design
- **In-Memory Caching**: Implemented repository-level caching to prevent redundant network calls between the Splash and Main screens.
- **Coordinated Transitions**: Coordinated animations where background elements (like the rising peach circle) and foreground content arrive in a staggered, professional sequence.

---

## 🛠 Tech Stack

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (100% Kotlin)
- **Architecture**: Clean Architecture (Presentation, Domain, Data layers)
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/) (with Logging Interceptor)
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/compose/)
- **Navigation**: [Jetpack Compose Navigation](https://developer.android.com/jetpack/compose/navigation)
- **Lifecycle**: ViewModel, StateFlow, Coroutines

---

## 📂 Project Structure

```text
com.arlekin.testpizzamobileapp
├── data
│   ├── mappers         # Data to Domain mapping logic
│   ├── remote          # Retrofit API interface & DTOs
│   └── repository      # Implementation of Domain repositories with caching
├── domain
│   ├── model           # Pure business logic models (Pizza, Size, Money)
│   ├── repository      # Repository interfaces
│   └── usecase         # Specific business rules (e.g., PriceCalculator)
└── presentation
    ├── navigation      # AppNavHost and screen routing
    ├── splash          # SplashScreen and SplashViewModel
    └── ui
        ├── components  # Reusable UI elements (PizzaImage, SizeSelector, etc.)
        ├── screens     # Main catalog screen logic
        └── theme       # Colors, Typography, and Shapes
```

## ⚙️ Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/TESTPizzaMobileApp.git
   ```
   
2. **Open in Android Studio**:
   Use **Android Studio Ladybug** or newer.
3. **Build & Run**:
   Sync Gradle and run the `app` module on an emulator (API 24+) or physical device.

---
