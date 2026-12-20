# China Hat — Minecraft 1.21.11 Fabric

This repository contains the Fabric client mod project and a GitHub Actions workflow.

- Right Shift opens the mod menu.
- The menu has an ON/OFF toggle.
- Target: Minecraft 1.21.11, Fabric, Java 21.

## Build
GitHub Actions runs `gradle build` after a push or via **Actions → Build China Hat → Run workflow**.
Download the `china-hat-mod` artifact from the completed workflow run.

Note: this initial project currently implements the menu/toggle only. The in-world hat renderer still needs to be added and tested before it can be described as the complete wearable-hat mod.
