# Restaurant Finder - Single HTML File

A simple, single-file web application to find restaurants near you. No installation required - just open in your browser!

## 🚀 Quick Start

### 1. Get Your Google API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a project or select existing one
3. Enable these APIs:
   - **Places API**
   - **Maps JavaScript API**
   - **Geocoding API** (for location text search)
4. Create an API key under "Credentials"
5. Copy your API key

### 2. Add Your API Key

Open `restaurant-finder.html` in a text editor and replace:

```javascript
const API_KEY = 'YOUR_API_KEY_HERE';
```

With your actual API key:

```javascript
const API_KEY = 'AIzaSyC...your-key-here';
```

### 3. Open and Use

1. **Desktop**: Double-click `restaurant-finder.html`
2. **Mobile**: Transfer the file to your phone and open with any browser
3. **Enter your location** in the text box (e.g., "San Francisco" or "New York, NY")
   - OR leave it empty to use GPS (will ask for permission)
4. Select cuisine, adjust radius, click "Find Restaurants"

## ✨ Features

- 📍 **Two ways to set location** - Type your city/address OR use GPS (no permissions required!)
- 🌍 **Smart location detection** - Works even if GPS is disabled
- 🍕 **20+ cuisines** - Italian, Chinese, Japanese, Mexican, and more
- 📏 **Adjustable radius** - 500m to 10km slider
- ⭐ **Top 5 results** - Sorted by Google ratings
- 🗺️ **Interactive map** - See restaurants with color-coded rating markers
- 📱 **Mobile-friendly** - Responsive design works on any device
- 🎨 **Beautiful UI** - Modern gradient design

## 🎨 Map Markers

Restaurants are color-coded by rating:
- 🟢 **Green** (4.5+) - Excellent
- 🟡 **Yellow-Green** (4.0-4.5) - Very Good
- 🟠 **Orange** (3.5-4.0) - Good
- 🔴 **Red** (Below 3.5) - Fair

## 📱 Usage Tips

### On Desktop
- Works in Chrome, Firefox, Safari, Edge
- Best with location services enabled
- Can bookmark for quick access

### On Mobile
- Works in any mobile browser
- **Add to Home Screen** for app-like experience:
  - iOS Safari: Tap share → "Add to Home Screen"
  - Android Chrome: Tap menu → "Add to Home screen"

### Without Location Access
If you don't want to share your location, you can manually edit the code to use a fixed location:

```javascript
// Replace the getCurrentPosition() call with:
userLocation = {
    lat: 37.7749,  // Your latitude
    lng: -122.4194  // Your longitude
};
```

## 🔧 How It Works

1. **Geolocation**: Uses browser's `navigator.geolocation` API
2. **Google Places API**: Searches nearby restaurants by cuisine
3. **Sorting**: Filters by rating, sorts, takes top 5
4. **Maps**: Shows results on interactive Google Map
5. **All in one file**: No server, no build process, no dependencies

## ⚠️ Important Notes

### CORS Proxy
The HTML file uses a CORS proxy (`allorigins.win`) to make API calls from the browser. This works for personal use but has limitations:
- May be slower than direct API calls
- Rate limits may apply
- For production, you should use a proper backend

### API Costs
- Google provides $200 free credit monthly
- Typical usage: ~0.01-0.05 cents per search
- Monitor usage in Google Cloud Console

### Security
- **Don't share your API key publicly**
- For personal use only, this is fine
- For public deployment, use a backend server

## 🐛 Troubleshooting

**"Please allow location access"**
- Click the location icon in browser address bar
- Enable location permissions for the file

**"No restaurants found"**
- Try a different cuisine
- Increase search radius
- Check if you're in an area with restaurants

**Map doesn't load**
- Wait a few seconds, it loads after results
- Check browser console for errors
- Verify API key has Maps JavaScript API enabled

**API Key Error**
- Make sure you enabled both Places API and Maps JavaScript API
- Check for typos in the API key
- Verify API key restrictions (if any)

## 📂 File Structure

```
restaurant-finder.html (13KB)
├── HTML structure
├── CSS styles (embedded)
└── JavaScript logic (embedded)
```

Everything is in one file - easy to backup, share, or modify!

## 🎯 Advantages Over Android App

- ✅ No installation required
- ✅ Works on any device with a browser
- ✅ Easier to update (just edit the file)
- ✅ No app store needed
- ✅ Smaller file size (~13KB vs ~5MB APK)
- ✅ Can use on desktop too
- ✅ Instant access via bookmark

## 🔄 Updates

To update your version:
1. Edit the HTML file directly
2. No compilation or build process needed
3. Refresh browser to see changes

## 📄 License

Free to use for personal purposes. Google Places API usage subject to Google's terms of service.

---

**Enjoy finding great restaurants!** 🍽️
