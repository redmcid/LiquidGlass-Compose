# LiquidGlass-Compose

[![Release](https://shields.io)](https://github.com)
[![JitPack](https://jitpack.io)](https://jitpack.io)
[![API](https://shields.io)](https://android-arsenal.com)
[![Kotlin](https://shields.io)](https://kotlinlang.org)
[![License: MIT](https://shields.io)](https://opensource.org)

A lightweight, **100% Kotlin** Jetpack Compose UI theme and component library bringing the **Liquid Glass** aesthetic to all Android devices—from **Android 8.0 (API 26)** up to the latest Android versions without heavy native dependencies or shader lag.

## ✨ Key Features

* **Adaptive Tier System (`GlassTier.AUTO`).** Automatically detects device OS capabilities at runtime:
  * **Android 8.0–11 (API 26–30) -> `LITE` Tier:** Uses lightweight translucent surfaces, diagonal sheen, and specular edge highlights for smooth 60fps performance on older hardware.
  * **Android 12+ (API 31+) -> `BASIC` Tier:** Enhances surfaces with richer edge lighting and deeper optical layering.
* **Zero External Bloat.** Built purely with standard Kotlin and Jetpack Compose APIs—no NDK, C++, or third-party rendering libraries required.
* **Ready-to-Use UI Components.** Includes `LiquidGlassTheme`, `LiquidGlassCard`, `LiquidGlassButton` (with tactile spring press physics), `LiquidGlassTopBar`, and `LiquidGlassSlider`.
* **Flexible Distribution.** Integrate via Gradle (JitPack), download the standalone `.aar`, or simply copy-paste the 4 standalone `.kt` source files directly into your project.

---

## 📱 Try the Demo App

Want to test how it looks and feels on your own device? Download the pre-built demo APK directly from the [Latest Release](https://github.com) page (`LiquidGlass-Demo-*.apk`).

---

## 📦 Installation

Choose whichever integration method fits your workflow best:

### Option 1: Gradle via JitPack (Recommended)

Add the JitPack repository to your `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

Then add the dependency to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.redmcid:LiquidGlass-Compose:v1.0.0-build")
}
```

### Option 2: Standalone `.aar` File

1. Download `LiquidGlass-Compose-*.aar` from the [Releases](https://github.com) page.
2. Place the file inside your app's `app/libs/` folder.
3. Add it to your module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation(files("libs/LiquidGlass-Compose-v1.0.0-build.aar"))
}
```

### Option 3: Copy-Paste `.kt` Source Files (Zero Dependencies)

Prefer keeping full control over the UI code without adding external libraries? Download the 4 Kotlin files from the [Releases](https://github.com) page and drop them into your project's theme package:
* `LiquidGlassConfig.kt`
* `LiquidGlassLite.kt`
* `LiquidGlassBasic.kt`
* `LiquidGlassComponents.kt`

---

## 🚀 Quick Start

Wrap your screen or application inside `LiquidGlassTheme` and use the glass components anywhere:

```kotlin
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.redmcid.liquidglass.*

@Composable
fun SampleGlassScreen() {
    var sliderValue by remember { mutableFloatStateOf(0.5f) }

    LiquidGlassTheme(
        config = LiquidGlassConfig(
            tier = GlassTier.AUTO,          // AUTO, LITE, or BASIC
            themeMode = GlassThemeMode.SYSTEM // SYSTEM, LIGHT, or DARK
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            LiquidGlassCard {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Liquid Glass Card")
                    Spacer(modifier = Modifier.height(12.dp))
                    LiquidGlassSlider(
                        value = sliderValue,
                        onValueChange = { sliderValue = it }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LiquidGlassButton(onClick = { /* Handle click */ }) {
                        Text("Tactile Glass Button")
                    }
                }
            }
        }
    }
}
```

---

## 🛠️ Building from Source

With Android SDK 35 and Gradle 8.9+ installed:

```bash
gradle :app:assembleDebug :liquidglass:testDebugUnitTest
```

## 📄 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.
