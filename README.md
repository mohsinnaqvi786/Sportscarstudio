# Sports Car Studio 3D — Android prototype v2

## What's included
- Android Studio project (Kotlin host + bundled WebView app)
- Interactive Three.js procedural 3D sports-car concept
- Drag-to-rotate, wheel zoom, pinch zoom
- Live paint color changes
- Engine bay inspection toggle and turbo visual detail toggle on install
- Free upgrade menu categories: engine, transmission, suspension, brakes, wheels/tyres, body kit
- Performance counters update when upgrades are installed

## Build
1. Install Android Studio and JDK 17.
2. Open this folder in Android Studio.
3. Wait for Gradle sync.
4. Run on an Android device or emulator (Android 7.0+).

## Internet requirement
Three.js is loaded from jsDelivr CDN, so the first 3D launch requires internet access. The app includes INTERNET permission. For a fully offline release, bundle the Three.js library locally.

## Model limitation
The car is a procedural 3D concept assembled from geometric meshes, not a licensed production vehicle model. It is interactive and rotatable, but the current upgrades are prototype gameplay/stat changes and selected visual toggles; they do not yet simulate real mechanical engineering or replace detailed manufacturer CAD parts. A later production build can replace the concept with a detailed licensed GLB model and mapped component variants.
