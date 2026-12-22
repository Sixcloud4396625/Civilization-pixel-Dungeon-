# The City — Surface Region Design

## Purpose

Add a living surface settlement to Civilization Pixel Dungeon. The City is the inhabited town whose drainage network is represented by the existing Sewers region. This is new Civilization project content, not a claim that the original Shattered Pixel Dungeon campaign already contains this playable surface map.

## World relationship

- The City is above ground: streets, homes, public square, market stalls, workshops, guard post, and service buildings.
- The Sewers are the underground drainage and maintenance network beneath it.
- At least one visible street access point should lead to a sewer entrance. A later pass can add multiple access points and connect them to distinct sewer locations.
- Dwarven Metropolis remains a separate settlement/region with its own architecture, government, and history. It should not be silently merged into this human/ surface City.

## First map slice

Build a compact, hand-authored town map before attempting a procedural city generator.

Suggested layout:
- Central market square as the visual anchor.
- Main street crossing the map, with smaller side lanes.
- A few enterable-looking building fronts (interiors can come later).
- Guard post near the main entrance.
- Market and workshop stalls.
- Sewer manhole or drainage gate visible on a street tile.
- A safe arrival/exit point.

The first version can use existing city terrain and painter assets as visual references, but should use a dedicated Civilization level class. Do not repurpose the campaign CityLevel: it contains campaign-specific Imp quest and transition behavior.

## Residents and atmosphere

The first map should feel inhabited, even before full schedules or economy exist:
- 2–3 neutral residents with simple dialogue.
- One market trader can be decorative initially; no functioning economy required.
- Ambient details such as lamps, crates, benches, carts, and street decoration can be added after the map compiles and loads.

## Lore boundaries

- The City being the surface settlement served by the Sewers is the Civilization project's worldbuilding premise.
- Exact dates, rulers, population, species mix, and the historical cause of the later dungeon state are undecided.
- Do not assume the City is the Dwarven Metropolis.
- Do not assume Demon Halls are already present in their later form.

## Technical constraints

- Keep the original campaign's SewerLevel and CityLevel unchanged.
- Add a dedicated surface City level and a controlled way to enter it for testing.
- Preserve normal save/load and a clear return route.
- Implement a small deterministic layout first; postpone procedural generation, interiors, shops, schedules, and quests.
- Verify that the Android debug build succeeds before describing the map as playable.

## Suggested implementation order

1. Inspect transition and level persistence APIs.
2. Add the dedicated surface City level and its map painter/layout.
3. Add a test entry/return route without changing the original campaign progression.
4. Add one resident and a short interaction.
5. Build and verify on Android.
