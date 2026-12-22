# Metropolis Prototype — Technical Slice

This is the first implementation slice for Civilization Pixel Dungeon. It is intentionally small and should be built without replacing the original campaign flow yet.

## Prototype goal

Create a safe, testable Dwarven Metropolis test area using the existing Shattered Lab engine. The first playable proof should demonstrate that the project can support a peaceful settlement with interactable residents.

## What the first slice includes

- A dedicated Metropolis test level, separate from the original City level.
- A compact hand-authored layout or deterministic layout, not a full procedural city generator.
- Two or three neutral residents using the existing NPC interaction framework.
- Short dialogue interactions, with no combat or quest economy required in the first pass.
- A visible exit/return route so the test level cannot trap the player.
- A distinct level title and basic localization strings.
- No changes to the original campaign's starting level until this test slice is stable.

## Existing engine pieces identified

- levels.Level and levels.RegularLevel: base level and procedural generation infrastructure.
- levels.CityLevel and levels.painters.CityPainter: useful reference for city terrain and visuals, but the original City level has campaign-specific quest and transition logic and should not be repurposed blindly.
- actors.mobs.npcs.NPC: base class for neutral, passive NPCs.
- Existing NPCs such as Imp, Wandmaker, and Blacksmith: examples of safe interaction, dialogue windows, and quest state.
- actors.mobs.DM100, DM200, and DM300: existing machine implementations; DM-300 is currently a boss class and should not be reused as a peaceful worker actor without a separate design.

## Art direction notes

The source contains several dwarf-related sprite assets in optional content packs, including a dwarf scientist and several server-dwarf sprites. These are leads for asset review, not approved final art. The first prototype should avoid depending on optional pack assets unless their registration, license, and visual style are confirmed.

## Engineering sequence

1. Confirm how a new game is initialized and how a test level can be entered without disturbing the original campaign.
2. Confirm level serialization, transitions, map dimensions, and NPC placement conventions.
3. Choose or create a suitable resident sprite.
4. Implement a dedicated test level and one simple resident interaction.
5. Add a second resident and one environmental interaction only after the first build succeeds.
6. Build the Android debug APK and inspect the result before calling the prototype playable.

## Not included yet

- Final protagonist species, occupation, or story.
- A full city map, schedules, shops, crafting, or economy.
- Rewriting the existing City, Caves, Prison, or Halls regions.
- Changing the role or behavior of DM-100, DM-200, or DM-300.
- A canon explanation for the later state of Demon Halls.

## Acceptance checks

- The Android debug build succeeds.
- The Metropolis test level can be entered and exited.
- NPCs are neutral and cannot accidentally become combat encounters.
- Interacting with a resident opens the correct dialogue.
- Saving and reloading preserves the test level and resident state.
- The original Shattered Lab campaign remains unchanged when the test area is not used.
