# Changelog

All notable changes to this fork are documented here.

## [Unreleased]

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
