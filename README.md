# Grama-Vasathi

## Problem Statement
Many city dwellers want to experience "Rural Life" (Agri-Tourism), but they are afraid of the lack of "Basic Hygiene" information. Local families have spare rooms but don't know how to "Market" their home-stay or what "Amenities" a city guest expects.

## Detailed Description (The Vision)
Grama-Vasathi is a "Rural Home-stay Accelerator." It acts as a guide for both the host and the guest. For the villager, it’s a "Hospitality School"—giving tips on room setup, hygiene, and food serving. For the guest, it’s a "Verified Catalog" of authentic farm-stays where they can live the "Matti-Vasane" (scent of the soil) experience.

## Features
### Host Training
- A checklist of "Guest Readiness" (Clean sheets, Safe water, Western toilet) in a Wizard/Stepper UI to guide hosts.
- "Hospitality School" guidance for room setup and food serving.

### Guest Experience
- **Farm Experience Activities:** Live local activities like "Cow Milking," "Field Plowing," and "Local Cooking".
- **Guest Booking:** A simple calendar interface to reserve rooms (Simulated).
- **Cultural Guide:** Information for city guests such as "How to greet locals" and "What to wear".

## Tech Stack
- **Frontend / UI:** Android (Kotlin), XML/Compose, Wizard/Stepper for checklist
- **Database:** Firebase for a searchable directory of farm-stays
- **Media:** High-quality gallery functionality for farm-stay images

## Installation Steps
1. Clone the repository: `git clone https://github.com/suchitrabp93/Grama-Vasathi.git`
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Set up Firebase:
   - Add your `google-services.json` file in the `app/` directory (if configured).

## Run Command
1. In Android Studio, select your target device (Emulator or Physical device).
2. Click the 'Run' button (or `Shift + F10`), or run via terminal:
   ```bash
   ./gradlew installDebug
   ```

## Folder Structure
```
Grama-Vasathi/
├── app/                  # Application source code
│   ├── src/main/java     # Kotlin/Java source files
│   ├── src/main/res      # Resources (layouts, drawables, etc.)
│   └── build.gradle.kts  # App-level Gradle configuration
├── gradle/               # Gradle wrapper
├── build.gradle.kts      # Project-level Gradle configuration
└── README.md             # Project documentation
```

## Future Improvements
- **Reverse Migration Impact:** Build features focusing on making villages an attractive economic destination.
- **Cultural Exchange Hub:** Enhancing features to bridge the Urban-Rural divide.
- **Real-time Host Readiness Score:** Automatically calculating the score based on checklist and reviews.
- **Advanced Filtering:** Allow filtering by "Activities" (e.g., Birdwatching).
