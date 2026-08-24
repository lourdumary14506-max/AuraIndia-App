# 🇮🇳 AuraIndia-App

A beautiful Android e-commerce application designed to help tourists discover, explore, and purchase authentic Indian products and travel experiences across diverse destinations.

![Platform](https://img.shields.io/badge/Platform-Android-green?style=flat-square)
![Language](https://img.shields.io/badge/Language-Java-orange?style=flat-square)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-blue?style=flat-square)
![Target SDK](https://img.shields.io/badge/Target%20SDK-34-blue?style=flat-square)

## ✨ Features

### 🏠 Home Screen
- Curated selection of popular destinations
- Horizontal gallery strip for visual inspiration
- Quick access to featured products

### 🎯 Destination Exploration
- Browse destinations across 5 tourism categories:
  - 🙏 **Spiritual**: Varanasi, Rishikesh
  - 🏛️ **Heritage**: Tamil Nadu, Jaipur
  - 🌿 **Nature**: Kerala, Himachal Pradesh
  - 🏔️ **Adventure**: Ladakh, Meghalaya
  - 🏖️ **Beach**: Goa, Andaman Islands
- Detailed destination information with events, tips, and photos
- Rich travel guides and local insights

### 🛍️ Shopping
- Comprehensive product catalog tied to destinations
- Categories: Handicrafts, Clothing, Food, Wellness, Gear, and more
- Authentic Indian products from local artisans
- Price-transparent catalog with detailed descriptions
- Product images from Unsplash CDN with offline fallbacks

### 🖼️ Gallery
- Beautiful collection of 20+ destination photos
- Mood-based gallery organization
- Inspirational travel content

### 🛒 Shopping Cart
- Add products to cart
- Manage cart items
- Persistent cart data with Room database

### 👤 User Profile
- User authentication (Login/Signup)
- Edit profile information
- View personalized mood strip gallery
- Local profile storage with Room database

## 🏗️ Architecture

**Clean Separation of Concerns:**

```
AuraIndia-App/
├── data/
│   ├── CatalogRepository.java      # Catalog data & products
│   ├── db/                          # Room Database
│   ├── catalog/                     # Data models
│   ├── repo/                        # Repository pattern
│   └── util/                        # Utilities
├── ui/
│   ├── MainActivity.java            # Main navigation hub
│   ├── AuthActivity.java            # Login/Signup
│   ├── SplashActivity.java          # App entry point
│   ├── fragment/                    # UI Fragments (Home, Cart, etc.)
│   ├── adapter/                     # RecyclerView adapters
│   ├── destination/                 # Destination detail screens
│   ├── product/                     # Product detail screens
│   ├── profile/                     # Profile management
│   └── util/                        # UI utilities
└── AuraApplication.java             # App initialization
```

## 🛠️ Tech Stack

### Core Framework
- **Android SDK 34** with API 24+ support
- **Java 17** language features
- **Gradle** build system

### Libraries & Dependencies
- **AndroidX**
  - AppCompat: Material design compatibility
  - Fragment: Modern fragment API
  - RecyclerView: Efficient list/grid display
  - CardView: Material card components
  - CoordinatorLayout: Advanced layout coordination
  - Lifecycle: LiveData & ViewModel for reactive UI

- **Material Design 3**
  - Modern UI components
  - Bottom Navigation
  - Material buttons & cards

- **Database**
  - Room ORM: Type-safe SQLite wrapper
  - Persistent local storage

- **Image Loading**
  - Glide: Efficient image caching & display

- **Testing**
  - JUnit 4
  - Espresso: UI automation testing

## 📦 Project Setup

### Prerequisites
- Android Studio (latest version)
- JDK 17 or higher
- Android SDK 34+

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/lourdumary14506-max/AuraIndia-App.git
   cd AuraIndia-App
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on emulator or device**
   ```bash
   ./gradlew installDebug
   ```

### Configuration

The app uses hardcoded catalog data (seed data) for destinations and products. No backend configuration required for basic functionality.

**Key Configuration Files:**
- `app/build.gradle`: Dependency management & SDK settings
- `settings.gradle`: Project structure
- `AndroidManifest.xml`: Permissions & activity declarations

## 🌍 Destinations Included

### 🙏 Spiritual
- **Varanasi**: Ancient ghats, spiritual awakening
- **Rishikesh**: Yoga capital, meditation retreats

### 🏛️ Heritage
- **Tamil Nadu**: Temple culture, classical arts
- **Jaipur**: Pink city, royal palaces

### 🌿 Nature
- **Kerala**: Backwaters, tea plantations
- **Himachal Pradesh**: Mountain retreats, adventure

### 🏔️ Adventure
- **Ladakh**: High-altitude lakes, spiritual monasteries
- **Meghalaya**: Living root bridges, waterfalls

### 🏖️ Beach
- **Goa**: Portuguese charm, coastal vibes
- **Andaman Islands**: Coral reefs, island hopping

## 📋 Permissions Required

The app requests the following permissions:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## 🎨 UI/UX Highlights

- **Bottom Navigation**: Easy access to 5 main sections
- **Fragment-based Navigation**: Smooth transitions
- **Material Design 3**: Modern, intuitive interface
- **Responsive Layouts**: ConstraintLayout for all screen sizes
- **Offline Support**: Images cached with Glide, data stored locally

## 💾 Database

**Room Database** manages:
- User profiles
- Shopping cart items
- Saved preferences
- Local data persistence

## 🧪 Testing

The project includes test dependencies:
```gradle
testImplementation 'junit:junit:4.13.2'
androidTestImplementation 'androidx.test.ext:junit:1.2.1'
androidTestImplementation 'androidx.test.espresso:espresso-core:3.6.1'
```

Run tests:
```bash
./gradlew test                  # Unit tests
./gradlew connectedAndroidTest  # Instrumented tests
```

## 📱 Minimum Requirements

- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Screen Sizes**: Phones & tablets
- **Network**: Internet required for image loading

## 🚀 Future Enhancements

Potential features for v2.0:
- 🔐 Backend authentication (Firebase/custom API)
- 💳 Payment integration (Razorpay/Stripe)
- 📍 Real-time location-based recommendations
- ⭐ User reviews & ratings
- 🗺️ Interactive maps for destinations
- 📲 Push notifications for travel deals
- 🌙 Dark mode support
- 🗣️ Multi-language support

## 📸 Screenshots

*Coming soon* - Feature images & app walkthrough

## 🤝 Contributing

This is a personal learning project. If you'd like to suggest improvements or report bugs, feel free to reach out!

## 📄 License

This project is open source and available for personal use and learning.

## 👨‍💻 About

**AuraIndia-App** is a personal Android development project created to demonstrate:
- Clean architecture principles
- Modern Android development practices
- UI/UX design with Material Design 3
- Local data persistence with Room
- Lifecycle-aware components
- Fragment-based navigation

Perfect for tourists exploring the diverse beauty and culture of India! 🇮🇳

## 📬 Contact & Links

- **GitHub**: [@lourdumary14506-max](https://github.com/lourdumary14506-max)
- **Email**: lourdumary14506@gmail.com *(optional - update as needed)*

---

**Made with ❤️ by an Android Developer | 2026**

*Last Updated: August 24, 2026*
