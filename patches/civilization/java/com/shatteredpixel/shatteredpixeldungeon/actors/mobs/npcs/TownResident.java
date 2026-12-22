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

public class TownResident extends NPC {

    public TownResident(int role) {
        switch (role) {
            case 1:
                spriteClass = BlacksmithSprite.class;
                break;
            case 2:
                spriteClass = WandmakerSprite.class;
                break;
            default:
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
                GameScene.show(new WndQuest(this, Messages.get(TownResident.class, "dialog"))));
        return true;
    }
}
