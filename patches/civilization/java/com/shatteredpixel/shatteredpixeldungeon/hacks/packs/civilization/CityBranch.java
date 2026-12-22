package com.shatteredpixel.shatteredpixeldungeon.hacks.packs.civilization;

import com.shatteredpixel.shatteredpixeldungeon.hacks.branches.Branch;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;

public class CityBranch extends Branch {

    // Branch IDs are part of the save format and must never be reused.
    public static final int ID = 100;
    public static final int DEPTH = 27;

    @Override
    public int id() {
        return ID;
    }

    @Override
    public int entryDepth() {
        return DEPTH;
    }

    @Override
    public int lastDepth() {
        return DEPTH;
    }

    @Override
    public Level newLevel(int depth) {
        return depth == DEPTH ? new CivilizationCityLevel() : null;
    }

    @Override
    public boolean open() {
        // This prototype is available from the Library without requiring a content-pack toggle.
        return true;
    }

    @Override
    public boolean noTeleport() {
        return true;
    }

    @Override
    public int lookRegion(int depth) {
        return 4;
    }

    @Override
    public int signColor() {
        return 0xD6B15A;
    }
}
