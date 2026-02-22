# Kotlin Desktop Tutorial #13: Multi-Window

Build a multi-window chat app with dynamic windows, shared state, and a system tray icon using Compose Desktop.

## Source Files

| File | Description |
|------|-------------|
| `src/main/kotlin/ChatData.kt` | Contact & Message data classes, ChatState singleton with shared mutable state |
| `src/main/kotlin/ContactList.kt` | Contact list UI with LazyColumn, avatars, status dots |
| `src/main/kotlin/ChatWindow.kt` | Chat window with messages, input bar, auto-reply, Enter-to-send |
| `src/main/kotlin/Main.kt` | Application entry point with Tray, main Window, dynamic chat Windows |

## Usage

```bash
./gradlew run
```

Click a contact to open their chat in a new window. Type a message and press Enter to send. Auto-replies arrive after a short delay. Each chat opens in its own window with staggered positioning.

## Topics Covered

- `application` composable for managing app lifecycle with multiple windows
- `Window` composable with `rememberWindowState` for position and size
- Dynamic window creation using for loops over mutable state lists
- `key()` composable for stable identity tracking of dynamic windows
- `Tray` composable for system tray icon with dropdown menu
- `BufferedImage` and Java 2D for programmatic tray icon creation
- `mutableStateListOf` and `mutableStateMapOf` for shared cross-window state
- `LaunchedEffect` for auto-scroll and auto-reply
- `onPreviewKeyEvent` for Enter-to-send keyboard handling

## Tech Stack

- Kotlin 2.1.0
- Compose Multiplatform 1.7.3
- Material3
- Gradle 8.10

Taught by CelesteAI
