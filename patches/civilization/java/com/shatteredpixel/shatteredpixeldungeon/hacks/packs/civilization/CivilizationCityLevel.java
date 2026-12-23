package com.shatteredpixel.shatteredpixeldungeon.hacks.packs.civilization;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.TownResident;
import com.shatteredpixel.shatteredpixeldungeon.hacks.branches.Branches;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;

public class CivilizationCityLevel extends Level {

    private static final int MAP_WIDTH = 27;
    private static final int MAP_HEIGHT = 27;

    {
        color1 = 0x4B6636;
        color2 = 0xE5D8B8;
    }

    @Override
    public String tilesTex() {
        return Assets.Environment.TILES_CITY;
    }

    @Override
    public String waterTex() {
        return Assets.Environment.WATER_CITY;
    }

    @Override
    protected boolean build() {
        setSize(MAP_WIDTH, MAP_HEIGHT);

        // A compact, hand-authored town plan: four building blocks, two side lanes,
        // a main street and a central market square.
        fill(1, 13, 25, 1, Terrain.EMPTY_SP);
        fill(13, 1, 1, 25, Terrain.EMPTY_SP);
        fill(9, 9, 9, 9, Terrain.EMPTY_SP);
        fill(5, 9, 1, 16, Terrain.EMPTY_SP);
        fill(21, 9, 1, 16, Terrain.EMPTY_SP);

        house(2, 2, 7, 7, 5, 8);
        house(18, 2, 7, 7, 21, 8);
        house(2, 18, 7, 7, 5, 18);
        house(18, 18, 7, 7, 21, 18);

        // Small green pockets soften the stone streets.
        fill(10, 10, 2, 1, Terrain.GRASS);
        fill(15, 15, 2, 1, Terrain.GRASS);

        // A public fountain marks the centre of the square.
        map[cell(13, 13)] = Terrain.WELL;

        int entry = cell(13, 25);
        map[entry] = Terrain.ENTRANCE_SP;
        transitions.add(new LevelTransition(this, entry,
                LevelTransition.Type.REGULAR_ENTRANCE, 0, 0,
                LevelTransition.Type.BRANCH_EXIT));

        int returnGate = cell(13, 1);
        map[returnGate] = Terrain.EXIT;
        transitions.add(new LevelTransition(this, returnGate,
                LevelTransition.Type.REGULAR_ENTRANCE, 0, 0,
                LevelTransition.Type.BRANCH_EXIT));

        return true;
    }

    private void house(int x, int y, int w, int h, int doorX, int doorY) {
        fill(x + 1, y + 1, w - 2, h - 2, Terrain.EMPTY_SP);

        for (int dx = 0; dx < w; dx++) {
            map[cell(x + dx, y)] = Terrain.WALL;
            map[cell(x + dx, y + h - 1)] = Terrain.WALL;
        }
        for (int dy = 0; dy < h; dy++) {
            map[cell(x, y + dy)] = Terrain.WALL;
            map[cell(x + w - 1, y + dy)] = Terrain.WALL;
        }
        map[cell(doorX, doorY)] = Terrain.DOOR;
    }

    private void fill(int x, int y, int w, int h, int terrain) {
        for (int dy = 0; dy < h; dy++) {
            for (int dx = 0; dx < w; dx++) {
                int px = x + dx;
                int py = y + dy;
                if (px > 0 && py > 0 && px < MAP_WIDTH - 1 && py < MAP_HEIGHT - 1) {
                    map[cell(px, py)] = terrain;
                }
            }
        }
    }

    private int cell(int x, int y) {
        return x + y * MAP_WIDTH;
    }

    @Override
    protected void createMobs() {
        // Market square and the four civic buildings now have residents.
        addResident(0, 10, 12); // market trader
        addResident(1, 16, 12); // master smith
        addResident(2, 13, 16); // archivist
        addResident(0, 5, 5);   // north-west shop
        addResident(1, 21, 5);  // north-east forge
        addResident(2, 5, 21);  // south-west archive
        addResident(0, 21, 21); // south-east home quarter
    }

    private void addResident(int role, int x, int y) {
        Mob resident = new TownResident(role);
        resident.pos = cell(x, y);
        mobs.add(resident);
    }

    @Override
    protected void createItems() {
        // The first town slice is a safe exploration space, not a loot floor.
    }

    @Override
    public boolean activateTransition(Hero hero, LevelTransition transition) {
        if (transition.type == LevelTransition.Type.REGULAR_ENTRANCE) {
            Branches.toLibrary(Branches.byId(CityBranch.ID));
            return true;
        }
        return false;
    }

    @Override
    public String tileName(int tile) {
        if (tile == Terrain.WELL) {
            return "Town fountain";
        }
        return super.tileName(tile);
    }

    @Override
    public String tileDesc(int tile) {
        if (tile == Terrain.WELL) {
            return "A stone fountain stands in the middle of the market square.";
        }
        return super.tileDesc(tile);
    }
}
