package com.shatteredpixel.shatteredpixeldungeon.hacks.packs.civilization;

import com.shatteredpixel.shatteredpixeldungeon.hacks.LibraryCatalog;
import com.shatteredpixel.shatteredpixeldungeon.hacks.branches.Branch;
import com.shatteredpixel.shatteredpixeldungeon.hacks.packs.ContentPack;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.watabou.noosa.Image;

import java.util.ArrayList;

public class CivilizationPack extends ContentPack {

    @Override
    public String id() {
        return "civilization";
    }

    @Override
    public Image icon() {
        return Icons.get(Icons.STAIRS);
    }

    @Override
    public ArrayList<LibraryCatalog.Section> sections() {
        return new ArrayList<>();
    }

    @Override
    public ArrayList<Branch> branches() {
        ArrayList<Branch> branches = new ArrayList<>();
        branches.add(new CityBranch());
        return branches;
    }
}
