# Android Tour Guide App

An Android Java tour guide app highlighting Egypt's top historical landmarks, restaurants, malls, and hotels across tabbed fragments.

## Key Improvements

- Replaced deprecated `jcenter()` with `mavenCentral()` and added `android:exported="true"` for Android 12+
- Implemented `ViewHolder` pattern and null-safety in `TheAdapterOfPlace`
- Fixed card layout (`wrap_content` root height, `centerCrop` image scaling, rounded cards, improved typography/spacing)
- Fixed `TabLayout` text/indicator contrast colors
