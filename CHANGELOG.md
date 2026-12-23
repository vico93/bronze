# Changelog

All notable changes to this fork are documented here.

## 2.3.2

### Changed

- Align the Fabric build with Minecraft 26.4.1.
- Update Fabric API to 0.170.0+26.4.1.

### Fixed

- Remove the advanced turtle crafting recipes and unlock advancements for bronze tools. CC: Wicked removed the advanced turtle (`computercraft:turtle_advanced`), so those files broke world creation when both mods were present; the normal turtle recipes remain.

## 2.3.1

### Added

- Bronze sword, axe, pickaxe, shovel and hoe can be equipped as ComputerCraft turtle upgrades, with crafting recipes for normal and advanced turtles when ComputerCraft is present.

### Changed

- Update KhazodaCore to 1.1.0+26.4.

## 2.3.0

### Changed

- Port Bronze to Minecraft 26.4 on Fabric. The Minecraft dependency allows 26.4 patch releases.
- Update Fabric Loader, Fabric API, and KhazodaCore for Minecraft 26.4; Java 25 is required.
- Migrate tin and bronze blocks to Minecraft's data-driven block sounds.

### Fixed

- Adapt the beacon's tin and bronze payment icons to the updated screen API.
- Preserve the trowel's first-person and third-person digging animations on Minecraft 26.4.
- Initialize the optional tin and bronze knives' mining rules through the updated registry API.
- Allow worlds to load when Farmer's Delight and its knife mining tag are absent.
- Preserve sickle harvesting and plucking sounds with the updated sound API.
