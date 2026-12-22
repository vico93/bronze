# Brief: align Bronze to Minecraft 26.4.1, update Fabric API, verify turtle upgrade models

Repo: Bronze fork (`vico93/bronze`), branch `26.4`, Fabric only
(`neoforge` module is commented out in `settings.gradle`).
Current state: mod version 2.3.1, Minecraft 26.4, Fabric API
0.169.3+26.4, Fabric Loader 0.20.1, KhazodaCore 1.1.0+26.4,
Loom 1.19.7. Working tree was clean at handoff.

## Why

1. The rest of the owner's modpack (CC:Wicked, TheSilverAge) already
   targets Minecraft 26.4.1. Bronze is still labeled/built against
   26.4, although its declared range already allows 26.4.1 at runtime.
2. Fabric API 0.170.0+26.4.1 is the current release (supports both
   26.4 and 26.4.1). KhazodaCore 1.1.0+26.4 and Fabric Loader 0.20.1
   are already the latest; do not change them.
3. ComputerCraft turtle upgrades defined only in `data/` render with
   the magenta/black missing model unless a matching client model
   exists at `assets/<namespace>/computercraft/turtle_upgrade/<name>.json`
   containing `{"type": "computercraft:item"}`
   (upstream issue cc-tweaked/CC-Tweaked#2358). The five bronze tool
   models were added in commit c0fb0de and should already be present;
   this slice verifies that instead of assuming it.

## Scope

- `gradle.properties`: `minecraft_version` 26.4 -> 26.4.1;
  `fabric_version` 0.169.3+26.4 -> 0.170.0+26.4.1.
  Keep `minecraft_version_range` as is unless the build proves it
  must change; if you change it, justify it in the report.
- Fix only the compile/API breakage, if any, that the 26.4.1 +
  Fabric API bump actually causes. Minimal changes, no behavior
  changes, no refactors.
- Verify the five client models exist and are correct:
  `common/src/main/resources/assets/bronze/computercraft/turtle_upgrade/bronze_{sword,axe,pickaxe,shovel,hoe}.json`,
  each exactly `{"type": "computercraft:item"}` (formatting may vary).
  Add/fix only if something is actually missing or wrong, and say so
  in the report either way.
- Update `README.md` where it names the Minecraft/Fabric API target
  (26.4 -> 26.4.1 wording; "26.4.x" phrasing may stay if still true).
- Add an `## Unreleased` section at the top of `CHANGELOG.md`
  describing the 26.4.1 alignment and Fabric API update.
  Do NOT bump the mod version; the owner decides version bumps.
- The built jar name must end up carrying 26.4.1
  (expected: `export/bronze-fabric-26.4.1-2.3.1.jar`).

## Guardrails / out of scope

- Do not edit `opencode.jsonc`, `.opencode/`, or any other gitignored
  personal config/skills. They are not part of this slice.
- Do not bump Loom (1.20.2 exists; intentionally not in this slice),
  Gradle, KhazodaCore, Fabric Loader, Mixin, or MixinExtras.
- Do not touch the disabled NeoForge module or its stale version
  properties.
- Do not change turtle upgrade balance/behavior: bronze stays
  iron-tier (enchantable, `consumeDurability: "when_enchanted"`,
  damageMultiplier sword 7.7 / axe 6.0), load conditions stay, and
  tin tools stay out of the turtle set.
- No new dependencies, repositories, network calls, or publishing
  configuration.
- Leave everything uncommitted and unpushed. Muse reviews the diff
  before any commit.

## Acceptance

All of the following must pass, with output quoted in the report:

1. `.\gradlew.bat build` succeeds.
2. The freshly built jar in `export/` is inspected (e.g. Python
   `zipfile`) and contains all five
   `assets/bronze/computercraft/turtle_upgrade/bronze_*.json` models
   and all five `data/bronze/computercraft/turtle_upgrade/bronze_*.json`
   upgrades; quote the listing.
3. The jar's `fabric.mod.json` shows the Minecraft dependency
   targeting 26.4.1 and `khazodacore >=1.1.0+26.4`; quote the
   `depends` block.
4. `git diff --check` is clean and `git status --short` shows only
   files this brief allows (plus this brief itself).

Stop only when acceptance passes or you hit a genuine blocker you
name exactly. A progress summary with errors remaining is not
completion. Report every deviation from this brief, including any
forced version change or behavior change made to get code compiling.

## Report

Append your report to the end of this file under a `## Report`
heading: what changed file by file, acceptance output, jar name,
and any deviation or blocker. Leave the work uncommitted.

## Report

### Changes by file

- `gradle.properties`: changed `minecraft_version` from `26.4` to `26.4.1` and `fabric_version` from `0.169.3+26.4` to `0.170.0+26.4.1`. The existing `minecraft_version_range=[26.4, 26.5)` was retained because it already includes 26.4.1 and the build did not require a range change. Loader, Loom, KhazodaCore, Java, mod version, and NeoForge properties were not changed.
- `README.md`: changed the target wording to Minecraft 26.4.1 and named Fabric API 0.170.0+26.4.1.
- `CHANGELOG.md`: added the requested top-level `## Unreleased` section describing the Minecraft 26.4.1 alignment and Fabric API update.
- `common/src/main/resources/assets/bronze/computercraft/turtle_upgrade/`: the five client models were already present and correct, so no model files were changed. Each contains `{"type":"computercraft:item"}`.
- `docs/brief-26.4.1-deps-turtle-models.md`: appended this report.

No compile/API fixes were required. The turtle upgrade data files, including the iron-tier enchantment and durability behavior, were left unchanged. `fabric.mod.json` continues to use the existing wildcard Fabric API dependency; the brief required the Gradle API coordinate and the Minecraft/KhazodaCore metadata checks below, so no additional metadata constraint was introduced.

### Acceptance

1. Build:

   Command: `.\gradlew.bat build`

   ```text
   > Task :fabric:build
   BUILD SUCCESSFUL in 1m 19s
   21 actionable tasks: 10 executed, 11 up-to-date
   ```

   The build also emitted a deprecation note and Javadoc warnings; they did not fail the build.

2. Fresh jar and resource listing:

   ```text
   JAR: bronze-fabric-26.4.1-2.3.1.jar
   CLIENT MODELS:
   assets/bronze/computercraft/turtle_upgrade/bronze_axe.json
   assets/bronze/computercraft/turtle_upgrade/bronze_hoe.json
   assets/bronze/computercraft/turtle_upgrade/bronze_pickaxe.json
   assets/bronze/computercraft/turtle_upgrade/bronze_shovel.json
   assets/bronze/computercraft/turtle_upgrade/bronze_sword.json
   DATA UPGRADES:
   data/bronze/computercraft/turtle_upgrade/bronze_axe.json
   data/bronze/computercraft/turtle_upgrade/bronze_hoe.json
   data/bronze/computercraft/turtle_upgrade/bronze_pickaxe.json
   data/bronze/computercraft/turtle_upgrade/bronze_shovel.json
   data/bronze/computercraft/turtle_upgrade/bronze_sword.json
   JAR CONTENT/JSON CHECK: PASS
   ```

   The archive inspection parsed every client model and confirmed each is exactly `{"type":"computercraft:item"}`. It also confirmed the five data upgrades retain `allowEnchantments: true` and `consumeDurability: "when_enchanted"`.

3. The jar's `fabric.mod.json` `depends` block:

   ```json
   {
     "fabric-api": "*",
     "fabricloader": ">=0.20.1",
     "java": ">=25",
     "khazodacore": ">=1.1.0+26.4",
     "minecraft": "~26.4.1"
   }
   ```

4. Final repository checks:

   `git diff --check` produced no output and therefore passed.

   ```text
   git status --short
    M CHANGELOG.md
    M README.md
    M gradle.properties
   ?? docs/
   ```

   `docs/` contains the supplied brief and this appended report. No other files are modified. The work remains uncommitted and unpushed.

### Jar

`export/bronze-fabric-26.4.1-2.3.1.jar`

### Deviations or blockers

None. No behavior changes, dependency additions, loader/Loom/Gradle/KhazodaCore bumps, NeoForge changes, or mod version bump were made.
