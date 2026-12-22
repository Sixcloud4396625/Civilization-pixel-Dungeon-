# First playable City slice

This is the first source-level implementation of the Civilization Pixel Dungeon surface City.

## What is included

- A dedicated Shattered Lab content-pack entry, registered by `scripts/apply-civilization.sh`.
- A separate Library branch (ID 100, depth 27) so the original campaign's City and Sewers are not changed.
- A deterministic 27x27 City map using the existing City tileset.
- Four small building blocks, a main street, side lanes, a central square and a fountain.
- Three neutral residents with short dialogue. Their visual roles reuse existing Shattered Lab sprites.
- A return transition to the Library.
- A repeatable build-time patch: gameplay source remains in this repository and is copied into the pinned Shattered Lab submodule during CI.

## Current limitations

- The manhole/sewer transition is not connected yet. It will be added with the first Civilization Sewers level.
- The buildings are map shells with simple interiors; no shops, schedules, economy or quests are implemented.
- Resident dialogue is a placeholder.
- The source has not yet been confirmed by an Android CI build. The next verification step is to run the workflow and fix any compiler or transition issues it reports.

## Test route

1. Start a new Shattered Lab run and enter the Library.
2. Find the **THE CITY** branch gate.
3. Enter the City, walk around the square and approach a resident to open dialogue.
4. Use the exit at the north end to return to the Library.
5. Save and reload while inside the City to check the branch and residents restore correctly.

Branch ID 100 is a save-format identifier. Do not change or reuse it after this prototype is released.
