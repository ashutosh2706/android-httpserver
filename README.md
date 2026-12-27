Android HTTP Server

<p align="center">
<strong>A lightweight HTTP server for Android, powered by NanoHTTPD.</strong>
</p>

<p align="center">
<img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android" />
<img src="https://img.shields.io/badge/Language-Java-orange?logo=openjdk" alt="Java" />
<img src="https://img.shields.io/badge/Min%20SDK-21-brightgreen" alt="Minimum SDK 21" />
<img src="https://img.shields.io/badge/NanoHTTPD-2.3.1-blue" alt="NanoHTTPD 2.3.1" />
<img src="https://img.shields.io/badge/Version-3.0.0-informational" alt="Version 3.0.0" />
</p>

Overview

Android HTTP Server is an Android application built around NanoHTTPD, a lightweight, embeddable HTTP server written in Java.

The project provides an Android-based foundation for running HTTP server functionality directly on an Android device.

Whether you're exploring embedded web servers, building local network services, or experimenting with HTTP communication on Android, this project is a starting point.

Features & Technology
Embedded HTTP Server: Uses NanoHTTPD to provide HTTP server functionality.
Native Android Application: Built using Java and AndroidX.
Lightweight Architecture: Uses NanoHTTPD instead of requiring a separate server process.
Material Design Components: Uses Google's Material Components for Android.
QR Code Support: Includes ZXing and JourneyApps barcode scanning dependencies.
Local Data Persistence: Includes Android Room database dependencies.
Tech Stack
Technology	Purpose
Java	Primary programming language
Android SDK	Android application platform
NanoHTTPD 2.3.1	Embedded HTTP server
AndroidX AppCompat	Backward-compatible UI
Material Components	UI components
ConstraintLayout	Android layouts
RecyclerView	List-based UI
Room	Local database
ZXing	Barcode and QR processing
Gradle	Build automation
Requirements

Before getting started, make sure you have:

Android Studio
Android SDK
JDK 8 or compatible Android Studio JDK
An Android device or emulator
Android Configuration
Configuration	Value
Application ID	com.android.httpserver
Minimum SDK	21 (Android 5.0)
Compile SDK	31
Target SDK	31
Version Name	3.0.0
Version Code	3
Android Gradle Plugin	7.0.0
Getting Started
1. Clone the repository
bash
git clone https://github.com/ashutosh2706/android-httpserver.git

2. Open the project

Open the cloned directory in Android Studio.

bash
cd android-httpserver


Allow Gradle to sync and download the required dependencies.

3. Build the application

Using Gradle:

bash
./gradlew build


On Windows:

bash
gradlew.bat build

4. Install on your device

Connect an Android device with USB debugging enabled, or start an emulator.

Run:

bash
./gradlew installDebug


You can also build and install the application directly through Android Studio.

Project Structure
text
android-httpserver/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       ├── res/
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle
│
├── gradle/
│   └── wrapper/
│
├── build.gradle
├── gradle.properties
├── settings.gradle
├── gradlew
├── gradlew.bat
│
└── server.py

Dependencies

The project uses the following major dependencies:

gradle
implementation 'org.nanohttpd:nanohttpd:2.3.1'

implementation 'androidx.appcompat:appcompat:1.2.0'
implementation 'com.google.android.material:material:1.3.0'
implementation 'androidx.constraintlayout:constraintlayout:2.0.4'
implementation 'androidx.recyclerview:recyclerview:1.2.1'
implementation 'androidx.cardview:cardview:1.0.0'

implementation 'com.google.zxing:core:3.5.2'
implementation 'com.journeyapps:zxing-android-embedded:4.3.0'

implementation 'androidx.room:room-runtime:2.4.2'

Additional Python Server

The repository also contains an optional Python-based file server (server.py).

It uses Flask to expose a shared folder over HTTP.

Run it

Install Flask:

bash
pip install flask


Start the server:

bash
python3 server.py


By default, it:

Uses ~/storage as its shared directory.
Listens on port 8080.
Provides a browser-based file listing.
Supports file uploads and downloads.
Supports creating directories.

Security note: The Python server listens on all network interfaces and does not implement authentication. Only run it on trusted networks and avoid exposing it directly to the public internet.

Contributing

Contributions, suggestions, and bug reports are welcome!

Fork this repository.
Create a feature branch.
Make your changes.
Test your changes.
Submit a pull request.
bash
git checkout -b feature/your-feature
git commit -m "Add: your feature"
git push origin feature/your-feature

License

Please refer to the repository for applicable licensing information.

Acknowledgements
NanoHTTPD — Lightweight embedded HTTP server.
Google Android — Android development platform.
ZXing — Barcode and QR code processing library.
JourneyApps — ZXing Android integration.

<p align="center">
<strong>Built with ❤️ for Android development.</strong>
</p>

<p align="center">
If you find this project useful, consider giving it a ⭐ on GitHub!
</p>