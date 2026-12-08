# Power Stones — Fabric 1.21.11

This is the starter source project for the Power Stones mod.

## Included
- Fabric project structure and metadata for Minecraft Java 1.21.11.
- Java 21 project configuration.
- All seven original stone pictures preserved in `design_refs/`.
- Design notes in `docs/DESIGN_PLAN.md`.

## Important
This is a starter project, not a finished playable mod and not a compiled `.jar`.
The images are preserved as source references; they have not been silently cropped,
recolored, or converted into game textures. The next development step is to prepare
transparent item textures and register the seven stone items.

## Build environment
Fabric's 1.21.11 setup guide specifies JDK 21. Open this folder in a Java/Gradle
development environment, allow Gradle to sync, then build after the required
dependencies resolve.
