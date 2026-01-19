# Villager Market (Fabric MVP) - 1.21.11

This is a **best-effort MVP rewrite** of the classic 1.12 Forge mod **Villager Market**.

## What works
- Adds a **Villager Market** block
- Right-click opens a screen
- Server scans nearby villagers and collects a **plain-text list** of their trades

## What does NOT work yet
- Actually executing trades via the UI
- Nice textures + scrolling UI
- "village boundary" detection (MVP uses a radius scan)

## Build
You need Gradle + JDK 17.

1. In this folder, run:
   - `gradle wrapper` (or use your IDE to create a wrapper)
2. Then:
   - `./gradlew runClient` (dev)
   - `./gradlew build` (jar output in `build/libs/`)

## Note about the screen data
This project wires the server-side **ExtendedScreenHandlerFactory**.
Depending on exact 1.21.11 mappings/API, you may need to add a small client packet to receive the text lines.
If you want, ask Skritch and we will add the proper packet path for your exact dev environment.
