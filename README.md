<div align="center">
  <h1>🏛️ Android Tour Guide App</h1>
  <p>A multi-tab native Android Java guide showcasing Egypt's top historical landmarks, restaurants, shopping malls, and hotels.</p>

  <p>
    <img src="https://img.shields.io/badge/Android-Java-3DDC84?style=for-the-badge&logo=android&logoColor=black" alt="Android" />
    <img src="https://img.shields.io/badge/Material-TabLayout-757575?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material Design" />
    <img src="https://img.shields.io/badge/Gradle-Maven_Central-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  </p>
</div>

---

## ✨ Features

- **4 Curated Categories** — Swipeable `ViewPager` tabs for **Historical Places**, **Food**, **Malls**, and **Hotels**
- **Polished Card UI** — Rounded `CardView` items with `centerCrop` photography, balanced spacing, and readable typography
- **Accessible Tab Contrast** — High-contrast white active tab text and indicator over the dark toolbar background
- **Smooth Scrolling** — `ViewHolder` pattern with null-safety checks in `TheAdapterOfPlace`
- **Modern Build Config** — Migrated from deprecated `jcenter()` to `mavenCentral()` and added `android:exported="true"`

---

## 🗂️ Key Files

```text
app/src/main/
├── AndroidManifest.xml                   # Launcher activity with android:exported="true"
├── java/.../
│   ├── MainActivity.java                 # Hosts TabLayout & ViewPager
│   ├── TheAdapter.java                   # FragmentPagerAdapter for the 4 tabs
│   ├── TheAdapterOfPlace.java            # ViewHolder-backed list adapter
│   ├── Place.java                        # Location data model
│   └── FragmentOf*.java                  # Historical, Food, Malls & Hotels fragments
└── res/layout/
    ├── activity_main.xml                 # High-contrast TabLayout & ViewPager
    └── theitems.xml                      # Modern rounded CardView layout
```

---

## 🚀 Setup

1. Clone this repository and open it in **Android Studio**.
2. Sync Gradle (`mavenCentral()` configured).
3. Build and run on an emulator or Android device.
