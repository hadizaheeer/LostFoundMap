# Lost & Found Map Mobile App – SIT305 Task 9.1P

## Overview

This project is an extension of the Lost & Found mobile application developed in Task 7.1P for SIT305 – Mobile Application Development at Deakin University.

The application integrates geo features and map functionality to allow users to create lost or found item adverts with location data and display all items on an interactive map.

The app supports location search, current GPS location retrieval, map marker display, and radius-based filtering of lost and found items.

---

## Features

### Lost & Found Advert Management
- Create new lost or found adverts
- Enter item details:
    - Post type (Lost / Found)
    - Name
    - Phone number
    - Description
    - Date
    - Category
- Save adverts locally using SQLite

### Location Features
- Search locations using OpenStreetMap autocomplete/geocoding
- Select locations from search results
- Retrieve current device location using GPS
- Store latitude and longitude with each advert

### Interactive Map
- Display all lost and found items on a map
- Show markers for each advert location
- Display user’s current location
- View item information through map markers

### Radius-Based Search
- Filter items based on distance from the user's current location
- Enter custom radius in kilometres
- Only nearby items are shown on the map

### Data Persistence
- SQLite database integration
- Advert history remains after app restart
- Timestamp stored for every advert

---

## Technologies Used

- Java
- Android Studio
- SQLite Database
- RecyclerView
- OpenStreetMap (OSMDroid)
- OpenStreetMap Nominatim API
- OkHttp
- Android Location Services

---

## Project Structure

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/lostfoundmap/
│   ├── MainActivity.java
│   ├── AddItemActivity.java
│   ├── DetailActivity.java
│   ├── MapActivity.java
│   ├── LocationSearchActivity.java
│   ├── LostFoundItem.java
│   ├── LostFoundDatabaseHelper.java
│   └── LostFoundAdapter.java
└── res/layout/
    ├── activity_main.xml
    ├── activity_add_item.xml
    ├── activity_detail.xml
    ├── activity_map.xml
    ├── activity_location_search.xml
    └── item_lost_found.xml
```

---

## How to Run the App

### Prerequisites

Ensure you have:

- Android Studio installed
- Android SDK configured
- Android Emulator or Android device
- Internet connection for map and location search functionality

### Installation Steps

1. Clone the repository:

```bash
git clone YOUR_GITHUB_LINK_HERE
```

2. Open the project in Android Studio.

3. Allow Gradle Sync to finish.

4. Run the application on an emulator or physical Android device.

5. Accept location permissions when prompted.

---

## How to Use the App

### Create an Advert

1. Open the app.
2. Click **Create a New Advert**.
3. Select:
    - Lost or Found
4. Enter:
    - Name
    - Phone Number
    - Description
    - Date
    - Category
5. Choose location by:
    - Searching a location, OR
    - Clicking **Get Current Location**
6. Click **Save**.

---

### View Advert Details

1. From the home screen, tap any advert.
2. View complete item information.
3. Remove an advert if required.

---

### Show Items on Map

1. From the home screen click:

**Show Lost & Found Items on Map**

2. View all item markers.

3. Enter a radius value (for example: `5 km` or `10 km`).

4. Click **Apply**.

5. Only items within the selected radius will be displayed.

---

## Radius-Based Search Logic

The application calculates the geographical distance between the user’s current location and saved advert locations using latitude and longitude coordinates.

Only items within the selected radius are displayed:

```java
if (distance <= radiusKm)
```

This enables nearby lost and found searching functionality.

---

## Screens Included

- Home Screen
- Create Advert Screen
- Location Search Screen
- Current Location Selection
- Interactive Map Screen
- Radius Search Filtering
- Advert Detail Screen

---

## Future Improvements

Possible future enhancements include:

- Real-time location updates
- Push notifications for nearby matches
- User authentication
- Cloud database integration
- Image upload support
- Advanced filtering and search

---

## License

This project was developed for educational purposes as part of SIT305 coursework at Deakin University.