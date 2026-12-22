#!/usr/bin/env bash
set -euo pipefail

ROOT="upstream/shattered-lab"
SRC="patches/civilization/java"
DEST="$ROOT/core/src/main/java"

if [[ ! -d "$ROOT/core/src/main/java" ]]; then
  echo "Shattered Lab submodule is missing."
  exit 1
fi

cp -R "$SRC"/. "$DEST"/
mkdir -p "$ROOT/core/src/main/assets/messages/packs"
cp patches/civilization/messages/packs/civilization.properties "$ROOT/core/src/main/assets/messages/packs/civilization.properties"

python3 - <<'PY'
from pathlib import Path

path = Path("upstream/shattered-lab/core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/hacks/packs/Packs.java")
source = path.read_text(encoding="utf-8")
needle = 'new com.shatteredpixel.shatteredpixeldungeon.hacks.packs.antiworld.alien.AntiworldAlien() //SHD'
addition = needle.replace("() //SHD", "(), //SHD") + '\n\t\t\tnew com.shatteredpixel.shatteredpixeldungeon.hacks.packs.civilization.CivilizationPack() // Civilization Pixel Dungeon'
if "hacks.packs.civilization.CivilizationPack" not in source:
    if needle not in source:
        raise SystemExit("Could not find the end of the Shattered Lab pack registry.")
    source = source.replace(needle, addition, 1)
    path.write_text(source, encoding="utf-8")
print("Applied Civilization Pixel Dungeon source and Library branch.")
PY
