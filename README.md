# Speed Boat (Fabric, Minecraft 26.3)

Adds a 4-seat speed boat (black hull, cyan neon trim, glass windshield, canopy arch).
Craft: iron ingots + glass pane + cyan dye, or find it in the Tools & Utilities tab.

## Build with GitHub (no PC setup)
1. Create a repo, upload everything in this folder (keep the .github folder).
2. Open the Actions tab -> build -> download the `speedboat-mod` artifact.
3. Put the jar in your mods folder with Fabric API 0.166.2+26.3 or newer.

## Build locally
Needs Java 25 and Gradle 9.5+: `gradle build` -> jar in build/libs/.

## Tuning
Speed, seat positions and passenger count are in SpeedBoatEntity.java.
Shape and colours are in client/BoatGeometry.java.
