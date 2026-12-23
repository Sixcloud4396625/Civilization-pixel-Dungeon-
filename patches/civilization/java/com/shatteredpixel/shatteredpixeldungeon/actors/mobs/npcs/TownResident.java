package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.BlacksmithSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ShopkeeperSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.WandmakerSprite;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndQuest;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundle;

public class TownResident extends NPC {

    private static final String ROLE = "civilization_role";
    private int role;

    public TownResident() {
        this(0);
    }

    public TownResident(int role) {
        setRole(role);
    }

    private void setRole(int role) {
        this.role = role;
        switch (role) {
            case 1:
                spriteClass = BlacksmithSprite.class;
                break;
            case 2:
                spriteClass = WandmakerSprite.class;
                break;
            default:
                this.role = 0;
                spriteClass = ShopkeeperSprite.class;
                break;
        }
    }

    @Override
    public boolean interact(Char ch) {
        if (ch != Dungeon.hero) {
            return false;
        }
        Game.runOnRenderThread(() ->
                GameScene.show(new WndQuest(this, Messages.get(TownResident.class, "dialog_" + role))));
        return true;
    }

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(ROLE, role);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        setRole(bundle.getInt(ROLE));
    }
}
