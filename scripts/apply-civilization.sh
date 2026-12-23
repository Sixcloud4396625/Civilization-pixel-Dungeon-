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
addition = needle.replace("() //SHD", "(), //SHD") + '\\n\\t\\t\\tnew com.shatteredpixel.shatteredpixeldungeon.hacks.packs.civilization.CivilizationPack() // Civilization Pixel Dungeon'
if "hacks.packs.civilization.CivilizationPack" not in source:
    if needle not in source:
        raise SystemExit("Could not find the end of the Shattered Lab pack registry.")
    source = source.replace(needle, addition, 1)
    path.write_text(source, encoding="utf-8")
print("Applied Civilization Pixel Dungeon source and Library branch.")
PY

# Apply the permanent Civilization debug signing configuration.
python3 - <<'PY'
from pathlib import Path

path = Path("upstream/shattered-lab/android/build.gradle")
source = path.read_text(encoding="utf-8")

signing_block = """    signingConfigs {
        civilizationDebug {
            storeFile file(System.getenv('CIV_KEYSTORE_FILE'))
            storePassword System.getenv('CIV_KEYSTORE_PASSWORD')
            keyAlias System.getenv('CIV_KEY_ALIAS')
            keyPassword System.getenv('CIV_KEY_PASSWORD')
        }
    }

"""
if "civilizationDebug" not in source:
    anchor = "android {\\n"
    if anchor not in source:
        raise SystemExit("Could not find the Android Gradle configuration block.")
    source = source.replace(anchor, anchor + signing_block, 1)

debug_anchor = "            versionNameSuffix '-INDEV'\\n"
debug_signing = "            signingConfig signingConfigs.civilizationDebug\\n"
if debug_signing.strip() not in source:
    if debug_anchor not in source:
        raise SystemExit("Could not find the debug build type signing insertion point.")
    source = source.replace(debug_anchor, debug_anchor + debug_signing, 1)

path.write_text(source, encoding="utf-8")
print("Applied permanent Civilization debug signing configuration.")
PY
