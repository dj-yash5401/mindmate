# Mind Mate - Mood Tracking App

## Overview
Mind Mate is a mood-tracking Android application designed for young adults (18-30) managing stress and anxiety. The app provides daily mood tracking, mental health tips, and journaling capabilities.

## Exam Requirements Implementation

### Color Scheme (60-30-10 Rule)
- **Primary (60%)**: Soft blue (#6A8CAF) - Used for backgrounds
- **Secondary (30%)**: Warm gray (#E0E0E0) - Used for cards and containers
- **Accent (10%)**: Coral (#FF6B6B) - Used for buttons and important actions

### Core Screens

#### 1. Home Screen (`activity_home.xml`)
- **Layout**: ConstraintLayout for responsive mood buttons + calendar
- **Features**:
  - Mood tracking sliders (Sleep, Mood, Hydration, Energy)
  - Progress cards showing mood and journal entries
  - Analyze button for mood analysis
  - Bottom navigation

#### 2. Tips Screen (`activity_tips.xml`)
- **Layout**: LinearLayout (vertical) inside ScrollView for cards
- **Features**:
  - Mental health advice cards with compact design
  - Mindfulness meditation tips with smaller images
  - Rainy calm video player with optimized controls
  - Additional wellness tips (Deep Breathing, Gratitude Practice)
  - **Redesigned for better screen fit**: Reduced padding, smaller elements, and improved layout structure

#### 3. Journal Screen (`activity_journal.xml`)
- **Layout**: FrameLayout for text entry overlay
- **Features**:
  - Compact journal entries display
  - Add Note button with optimized overlay
  - Mood selection with emoji icons and smaller buttons
  - Text entry for journaling with reduced height
  - Delete functionality for entries with smaller icons
  - **Redesigned for better screen fit**: Reduced padding, smaller elements, and improved layout structure

#### 4. Profile Screen (`activity_profile.xml`)
- **Layout**: LinearLayout (horizontal) for avatar + settings icon
- **Features**:
  - Compact user profile information with smaller avatar
  - Mood tracker with emoji indicators and color-coded slider
  - Entry counters (Mood and Journal entries)
  - Achievements section with scrollable content
  - Logout functionality
  - **Redesigned for better screen fit**: Reduced padding, smaller elements, and improved layout structure

#### 5. Settings Screen (`activity_settings.xml`)
- **Layout**: LinearLayout for settings options
- **Features**:
  - Email settings
  - Language settings
  - Report issues
  - Data privacy regulations
  - Back navigation

### Key Views Used
- **TextView**: For labels, titles, and content
- **Button/ImageButton**: For navigation and interactions
- **EditText**: For journal entry input
- **ImageView**: For profile avatars and mood icons
- **SeekBar**: For mood tracking sliders
- **CardView**: For content containers
- **LinearLayout**: For organizing content
- **ConstraintLayout**: For responsive layouts
- **FrameLayout**: For overlay functionality

### Navigation
- **Intent-based navigation** between all 4 core screens
- Settings button in Profile opens placeholder SettingsActivity
- Bottom navigation bar for easy screen switching
- Back button functionality in Settings screen

### Creativity Features
- **Color-coded mood buttons**: Green=happy, Red=angry, Blue=sad, Orange=neutral, Purple=amazing
- **Emoji mood selection** in journal overlay
- **Mood slider visualization** with color gradients
- **Achievement system** with checkmarks
- **Progress tracking** with entry counters

### File Structure
```
app/src/main/
├── java/com/example/mindmate20/
│   ├── MainActivity.kt (Home screen)
│   ├── TipsActivity.kt
│   ├── JournalActivity.kt
│   ├── ProfileActivity.kt
│   └── SettingsActivity.kt
├── res/
│   ├── layout/
│   │   ├── activity_home.xml
│   │   ├── activity_tips.xml
│   │   ├── activity_journal.xml
│   │   ├── activity_profile.xml
│   │   └── activity_settings.xml
│   ├── values/
│   │   ├── colors.xml (Semantic color names)
│   │   └── strings.xml (All text strings)
│   └── AndroidManifest.xml
└── build.gradle.kts
```

### Dependencies
- androidx.appcompat:appcompat
- androidx.constraintlayout:constraintlayout
- androidx.cardview:cardview
- com.google.android.material:material

### Exam Compliance
✅ **Color Scheme**: 60-30-10 rule implemented with semantic names
✅ **Layouts**: Correct layout types used as specified
✅ **Views**: All required view types implemented
✅ **Strings**: All text in strings.xml
✅ **Navigation**: Intent-based navigation between screens
✅ **Creativity**: Color-coded buttons and emoji mood selection
✅ **Comments**: XML files commented with exam-relevant choices
✅ **Margins/Padding**: Consistent 16dp spacing used

### Running the App
1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or physical device
4. The app will start on the Home screen
5. Use bottom navigation to switch between screens
6. Settings button opens the Settings screen
7. Add Note button in Journal shows overlay for new entries

### Build Status
✅ **Build Successful**: The app compiles and builds without errors
✅ **Resource Issues Fixed**: All drawable resource references have been corrected
✅ **Compose Dependencies Removed**: Project converted from Jetpack Compose to XML layouts
✅ **All Screens Redesigned**: Profile, Tips, and Journal screens optimized for better screen fit
✅ **Final Testing Complete**: All layouts, navigation, and functionality verified

The app is designed to be clean, exam-friendly, and follows all specified requirements while maintaining a modern, user-friendly interface.
