# Restaurant Finder Android App

An Android application that helps you find the top 5 restaurants near your location based on your preferred cuisine, using Google Places API.

## Features

- **Location-based search**: Uses your current location to find nearby restaurants
- **Adjustable search radius**: Slider to customize search radius from 500m to 10km
- **Cuisine selection**: Choose from 20+ cuisine types (Italian, Chinese, Japanese, Mexican, Indian, Thai, and more)
- **Top-rated results**: Shows the top 5 restaurants sorted by Google ratings
- **Detailed information**: Displays restaurant name, address, rating, number of reviews, and current open/closed status
- **Interactive map view**: Visualize restaurant locations on a map with color-coded rating markers
- **Custom map markers**: Pins show ratings with color indicators (green for 4.5+, orange for lower ratings)

## Prerequisites

Before you can run this app, you need:

1. **Android Studio** (Latest version recommended)
2. **Google Places API Key** (See setup instructions below)
3. **Android device or emulator** running Android 7.0 (API level 24) or higher

## Getting Your Google Places API Key

1. Go to the [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Enable the **Places API** for your project:
   - Go to "APIs & Services" > "Library"
   - Search for "Places API"
   - Click on it and press "Enable"
4. Create credentials:
   - Go to "APIs & Services" > "Credentials"
   - Click "Create Credentials" > "API Key"
   - Copy your API key
5. (Optional but recommended) Restrict your API key:
   - Click on the API key you just created
   - Under "Application restrictions", select "Android apps"
   - Add your app's package name: `com.example.restaurantfinder`
   - Add your SHA-1 certificate fingerprint

## Setup Instructions

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd Restaurant-Finder
```

### Step 2: Add Your API Key

Open `app/src/main/java/com/example/restaurantfinder/MainActivity.kt` and replace the placeholder with your actual API key:

```kotlin
private val apiKey = "YOUR_API_KEY_HERE"  // Replace with your actual API key
```

**Important**: For production apps, you should store API keys securely using:
- `local.properties` file (not committed to git)
- Android BuildConfig
- Secure key management services

### Step 3: Open in Android Studio

1. Launch Android Studio
2. Click "Open an Existing Project"
3. Navigate to the Restaurant-Finder directory and select it
4. Wait for Gradle to sync and download dependencies

### Step 4: Run the App

1. Connect an Android device via USB (with USB debugging enabled) or start an Android emulator
2. Click the "Run" button (green play icon) in Android Studio
3. Select your device/emulator from the list
4. The app will install and launch automatically

## How to Use

1. **Launch the app**: Open Restaurant Finder on your device
2. **Grant location permission**: When prompted, allow the app to access your location
3. **Select a cuisine**: Choose your preferred cuisine type from the dropdown menu
4. **Adjust search radius**: Use the slider to set your desired search radius (500m to 10km)
5. **Find restaurants**: Tap the "Find Restaurants" button
6. **View results**: Browse the top 5 restaurants sorted by rating
7. **View on map**: Tap the "View on Map" button to see all restaurants on an interactive map with rating markers

## Permissions

The app requires the following permissions:

- `ACCESS_FINE_LOCATION`: To get your precise location
- `ACCESS_COARSE_LOCATION`: Fallback for approximate location
- `INTERNET`: To communicate with Google Places API

## Project Structure

```
Restaurant-Finder/
├── app/
│   ├── build.gradle                          # App-level Gradle config
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml           # App manifest with permissions
│           ├── java/com/example/restaurantfinder/
│           │   ├── MainActivity.kt           # Main screen with cuisine selection and radius slider
│           │   ├── RestaurantListActivity.kt # Results screen with map button
│           │   ├── MapActivity.kt            # Map view with restaurant markers
│           │   ├── Restaurant.kt             # Data model with coordinates
│           │   ├── RestaurantAdapter.kt      # RecyclerView adapter
│           │   └── PlacesApiService.kt       # Google Places API integration
│           └── res/
│               ├── layout/                   # XML layouts
│               │   ├── activity_main.xml
│               │   ├── activity_restaurant_list.xml
│               │   ├── activity_map.xml
│               │   └── item_restaurant.xml
│               └── values/                   # Resources (strings, colors, themes)
│                   ├── strings.xml
│                   ├── colors.xml
│                   └── themes.xml
├── build.gradle                              # Project-level Gradle config
├── settings.gradle                           # Gradle settings
└── README.md                                 # This file
```

## Technologies Used

- **Kotlin**: Primary programming language
- **Android SDK**: Android application framework
- **Google Play Services Location**: For getting user location
- **Google Places API**: For restaurant search and data
- **Google Maps SDK**: For displaying interactive maps
- **OkHttp**: HTTP client for API requests
- **Gson**: JSON parsing
- **Coroutines**: Asynchronous programming
- **RecyclerView**: For displaying restaurant list
- **Material Design Components**: For modern UI with sliders

## Troubleshooting

### Location not working
- Ensure location services are enabled on your device
- Check that you've granted location permissions to the app
- Try moving to a different location or using a different device

### No restaurants found
- Try selecting a different cuisine
- Increase your search radius using the slider (up to 10km)
- Check that you're in an area with restaurants
- Verify your API key is valid and has the Places API enabled

### API errors
- Verify your API key is correct
- Check that Places API is enabled in Google Cloud Console
- Ensure you haven't exceeded your API quota
- Check the Logcat in Android Studio for detailed error messages

### Build errors
- Make sure you're using Android Studio with Gradle plugin 8.1.0+
- Verify internet connection for downloading dependencies
- Try "File" > "Invalidate Caches / Restart" in Android Studio
- Run `./gradlew clean build` from the command line

## API Costs

Google Places API is a paid service, but Google provides:
- $200 free credit per month
- First 1000 requests per month are typically free
- Monitor your usage in Google Cloud Console

## Future Enhancements

Potential features to add:
- Ability to open in Google Maps for navigation
- Restaurant photos in the list and map
- More filtering options (price level, currently open, specific dietary restrictions)
- Favorites/bookmarks with local storage
- Share restaurant details with friends
- Multiple language support
- Restaurant details page with reviews
- Directions and estimated travel time

## License

This project is open source and available under the MIT License.

## Support

For issues, questions, or contributions, please open an issue in the repository.
