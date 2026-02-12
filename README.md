# StyleMart 🛍️

<div align="center">
  <img src="screenshots/Home.png" alt="StyleMart Logo" width="200"/>
  <p><strong>A Modern Android E-Commerce Application</strong></p>
  <p>Built with Jetpack Compose and Material Design 3</p>
</div>

---

## 📱 About StyleMart

StyleMart is a modern, feature-rich e-commerce Android application that provides users with a seamless shopping experience. Built entirely with Jetpack Compose, it showcases contemporary Android development practices with a beautiful, intuitive user interface.

The app allows users to browse fashion items across multiple categories, manage their wishlist, and complete purchases through a streamlined shopping cart experience.

---

## ✨ Features

### Core Functionality
- **🏠 Product Browsing**: Explore products across multiple categories (All, Tops, Dresses, Shoes, Bags, Accessories)
- **🔍 Smart Search**: Quickly find products by brand name or style
- **❤️ Wishlist**: Save favorite items for later with a simple heart tap
- **🛒 Shopping Cart**: Add items, adjust quantities, and view real-time price calculations
- **📦 Order Management**: Complete checkout with order confirmation
- **🏷️ Product Details**: View comprehensive information including brand, size, pricing, and condition

### User Experience
- **Smooth Navigation**: Seamless transitions between screens using Jetpack Navigation
- **Category Filtering**: Quick access to specific product categories
- **Condition Badges**: Clear indicators for product condition (Like New, Good, New with Tags)
- **Discount Display**: Prominent discount percentages with original pricing
- **Quantity Controls**: Easy increment/decrement controls in the cart
- **Visual Feedback**: Interactive elements with hover states and animations

---

## 🎨 Screenshots

<div align="center">
  <table>
    <tr>
      <td align="center">
        <img src="screenshots/Home.png" width="250" alt="Home Screen"/><br/>
        <sub><b>Home Screen</b></sub>
      </td>
      <td align="center">
        <img src="screenshots/Navigation.png" width="250" alt="Category Filter"/><br/>
        <sub><b>Category Filtering</b></sub>
      </td>
      <td align="center">
        <img src="screenshots/Screen3.png" width="250" alt="Product Browse"/><br/>
        <sub><b>Browse Products</b></sub>
      </td>
    </tr>
    <tr>
      <td align="center">
        <img src="screenshots/CartDetails.png" width="250" alt="Shopping Cart"/><br/>
        <sub><b>Shopping Cart</b></sub>
      </td>
      <td align="center">
        <img src="screenshots/OrderedPlaced.png" width="250" alt="Empty Cart"/><br/>
        <sub><b>Order Confirmation</b></sub>
      </td>
    </tr>
  </table>
</div>

---

## 🛠️ Tech Stack

### Core Technologies
- **Language**: [Kotlin](https://kotlinlang.org/) - Modern, concise, and safe programming language
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern declarative UI toolkit
- **Design System**: [Material Design 3](https://m3.material.io/) - Latest Material Design guidelines

### Architecture & Libraries
- **Architecture Pattern**: MVVM (Model-View-ViewModel)
- **State Management**: Compose State & ViewModel
- **Navigation**: [Jetpack Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- **Dependency Injection**: Manual DI (can be extended with Hilt/Dagger)

### Additional Components
- **Lifecycle**: Android Lifecycle components
- **Coroutines**: Asynchronous programming
- **Flow**: Reactive data streams

---

## 📂 Project Structure

```
StyleMart/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/stylemart/
│   │   │   │   ├── data/
│   │   │   │   │   └── DataSource.kt          # Sample product data
│   │   │   │   ├── model/
│   │   │   │   │   ├── Product.kt             # Product data class
│   │   │   │   │   ├── CartItem.kt            # Cart item model
│   │   │   │   │   └── StyleMartViewModel.kt  # Main ViewModel
│   │   │   │   ├── screens/
│   │   │   │   │   ├── HomeScreen.kt          # Main browsing screen
│   │   │   │   │   ├── DetailScreen.kt        # Product details
│   │   │   │   │   ├── CartScreen.kt          # Shopping cart
│   │   │   │   │   └── WishlistScreen.kt      # Saved items
│   │   │   │   ├── ui/
│   │   │   │   │   └── theme/
│   │   │   │   │       ├── Color.kt           # Color palette
│   │   │   │   │       ├── Theme.kt           # App theme
│   │   │   │   │       └── Type.kt            # Typography
│   │   │   │   └── MainActivity.kt            # Entry point
│   │   │   └── res/
│   │   │       ├── drawable/                  # Icons and images
│   │   │       ├── values/                    # Strings, dimensions
│   │   │       └── AndroidManifest.xml
│   │   └── test/                              # Unit tests
│   └── build.gradle.kts
├── screenshots/                                # App screenshots
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: [Download Latest Version](https://developer.android.com/studio) (Hedgehog or newer recommended)
- **JDK**: Version 17 or higher
- **Android SDK**: API Level 24 (Android 7.0) or higher
- **Gradle**: 8.0+ (included with Android Studio)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/MagbulBasha2/StyleMart.git
   cd StyleMart
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory and select it

3. **Sync Gradle**
   - Wait for Gradle to sync and download dependencies
   - This may take a few minutes on first run

4. **Run the app**
   - Connect an Android device via USB with USB debugging enabled, OR
   - Create an Android Virtual Device (AVD) in Android Studio
   - Click the "Run" button (▶️) or press `Shift + F10`

---

## 💻 Building the Project

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

### Run Tests
```bash
./gradlew test
```

---

## 🎯 Key Features Explained

### Product Browsing
The home screen displays a grid of products with category filters at the top. Each product card shows:
- Product image with color-coded background
- Brand name
- Product title
- Size information
- Current price and original price
- Discount percentage
- Condition badge
- Wishlist heart icon

### Shopping Cart
Users can add items to their cart with the following features:
- View all cart items with product details
- Adjust quantities using +/- buttons
- Remove items with delete icon
- Real-time total price calculation
- Proceed to checkout button

### State Management
The app uses a centralized ViewModel to manage:
- Product list
- Wishlist items
- Cart items and quantities
- Category filters
- Search queries

---

## 🎨 Design System

### Color Palette
The app uses a pink-based Material Design 3 color scheme:
- **Primary**: `#B85C8C` (Pink)
- **Background**: `#FFFFFF` (White)
- **Card Backgrounds**: Pastel colors (Pink, Green, Blue, Yellow)

### Typography
- **Font Family**: Default system font (Roboto on most devices)
- **Display**: Large titles and headers
- **Body**: Product descriptions and general text
- **Label**: Buttons and small text

---

## 🔮 Future Enhancements

- [ ] User authentication and profiles
- [ ] Payment gateway integration
- [ ] Order history and tracking
- [ ] Product reviews and ratings
- [ ] Advanced filtering (price range, brand, rating)
- [ ] Size guide and recommendations
- [ ] Push notifications for deals
- [ ] Dark mode support
- [ ] Multi-language support
- [ ] Offline mode with local caching
- [ ] Social sharing features
- [ ] AR try-on for fashion items

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Coding Guidelines
- Follow Kotlin coding conventions
- Write meaningful commit messages
- Add comments for complex logic
- Update documentation as needed
- Ensure all tests pass before submitting PR

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Magbul Basha**

- GitHub: [@MagbulBasha2](https://github.com/MagbulBasha2)
- LinkedIn: [Connect with me](https://www.linkedin.com/in/magbulbasha)

---

## 🙏 Acknowledgments

- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Material Design 3 Guidelines](https://m3.material.io/)
- [Android Developers Community](https://developer.android.com/community)
- Icons and illustrations used in the app

---

## 📞 Support

If you encounter any issues or have questions:
- 🐛 [Open an Issue](https://github.com/MagbulBasha2/StyleMart/issues)
- 💬 [Start a Discussion](https://github.com/MagbulBasha2/StyleMart/discussions)
- 📧 Email: your.email@example.com

---

## ⭐ Show Your Support

If you find this project helpful, please consider giving it a ⭐ on GitHub!

---

<div align="center">
  <p>Made with ❤️ using Jetpack Compose</p>
  <p>© 2025 StyleMart. All rights reserved.</p>
</div>
