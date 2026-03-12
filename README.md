# Product Browser Sample

A **Kotlin Multiplatform Mobile (KMM)** product catalog app built with **Compose Multiplatform**, following **Clean Architecture**. It uses the [DummyJSON Products API](https://dummyjson.com/docs/products) to display, search, and filter products on Android and iOS.

## Business Requirements

- **Product list**: Scrollable list with thumbnail, title, and price; tap to open detail.
- **Product detail**: Title, description, brand, price, rating, and image.
- **Search**: Search bar with debounced requests to `/products/search?q=keyword`.
- **Category filter (bonus)**: Filter products by category via `/products/category/{category}`.

## Architecture

The app follows **Clean Architecture** with clear separation:

- **Domain**: `Product` model, `ProductRepository` interface, use cases (`GetProductsUseCase`, `SearchProductsUseCase`, `GetProductByIdUseCase`, `GetCategoriesUseCase`, `GetProductsByCategoryUseCase`).
- **Data**: Ktor `ProductApiService`, DTOs, mappers, `ProductRepositoryImpl`.
- **Presentation**: ViewModels (StateFlow), UI state (sealed classes), Compose screens and components.

Navigation is handled in the root composable with a simple sealed class (`Screen.List` / `Screen.Detail(id)`).

## Tech Stack

- **Kotlin Multiplatform** (Android + iOS)
- **Compose Multiplatform** (shared UI)
- **Ktor Client** (networking, timeouts, JSON via kotlinx.serialization)
- **Coil 3** (image loading from URLs)
- **Koin** (dependency injection)
- **StateFlow** + **Coroutines** (state and concurrency)

## Project Structure

```
composeApp/src/
├── commonMain/kotlin/.../shared/
│   ├── data/
│   │   ├── remote/          # DTOs, ProductApiService
│   │   ├── repository/      # ProductRepositoryImpl
│   │   └── ProductMapper.kt
│   ├── domain/
│   │   ├── model/           # Product
│   │   ├── repository/      # ProductRepository, Category
│   │   └── usecase/         # GetProducts, Search, GetById, Categories, ByCategory
│   ├── presentation/
│   │   ├── state/           # ProductListState, ProductDetailState
│   │   ├── viewmodel/       # ProductListViewModel, ProductDetailViewModel
│   │   ├── ui/              # Screens, ProductItem, SearchBar, CategoryChips
│   │   └── navigation/      # Screen
│   └── di/                  # Koin appModule, initKoin, createHttpClient (expect/actual)
├── androidMain/             # MainActivity, Ktor OkHttp engine
├── iosMain/                 # MainViewController, Ktor Darwin engine
└── commonTest/              # GetProductsUseCaseTest
```

## How to Run

### Android

```bash
./gradlew :composeApp:installDebug
```

Or open the project in Android Studio and run the `composeApp` configuration on a device or emulator.

### iOS

1. Build the Compose framework:
   ```bash
   ./gradlew :composeApp:linkReleaseFrameworkIosSimulatorArm64
   ```
2. Open the iOS app project (e.g. the Xcode project that consumes the framework) and run on a simulator or device.

If the repo includes an `iosApp` or similar Xcode project, open it in Xcode and run. The shared UI and logic are in the `composeApp` KMP module; the iOS app should call `MainViewController()` as the root Compose UI.

## Assumptions and Trade-offs

- **Single module**: Clean Architecture is implemented via packages inside `composeApp` (shared code in `commonMain`), not separate Gradle modules for `shared` / `androidApp` / `iosApp`.
- **No caching**: All data is fetched from the API; no local cache or offline support.
- **Simple navigation**: In-memory navigation state (no Compose Navigation or deep links).
- **Koin init**: Called from `MainActivity` (Android) and from the root composable in `MainViewController` (iOS), with a guard so it runs only once.

## Unit Test

At least one unit test is included: `GetProductsUseCaseTest` in `commonTest`. It uses a fake `ProductRepository` and asserts that `GetProductsUseCase` returns the mapped domain products.

Run tests:

```bash
./gradlew :composeApp:allTests
# or
./gradlew :composeApp:testDebugUnitTest
```

## API

- Base URL: `https://dummyjson.com`
- Endpoints used: `GET /products`, `GET /products/search?q=`, `GET /products/{id}`, `GET /products/categories`, `GET /products/category/{category}`.

## License

This project is for evaluation/portfolio use.
