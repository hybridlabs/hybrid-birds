# Changelog for [Hybrid Birds](https://github.com/hybridlabs/hybrid-birds)

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

- Fixed birds overspawning after upgrading from 1.3.3 or earlier. Old spawn configs are now backed up and regenerated with the CREATURE spawn group.
- Baby variants were removed from the rooster, puffin, albatross, pelican and seagull. Spawn eggs and commands can no longer create babies of these birds, which fixes the client crash when a baby puffin was rendered.
- Bred, hatched and spawn-egg birds are now flagged persistent, so they no longer disappear after you leave and return.
- Guinea fowl breeding now actually produces the documented one to four keets instead of always one.

### Developer notes

- 1.3.4 moved birds to the `CREATURE` spawn group, but `HSConfig.dataVersion` stayed at 5. Existing configs kept the old `hybrid_birds:*` spawn groups, whose entities are now registered under `CREATURE`, so the spawner never counted them against the old group's cap. Bumped `dataVersion` to 6 so `ConfigHelper` resets stale configs.
- All birds share the distance-despawn check in `BaseFlyingAnimal`. Spawn-egg birds were not marked persistent, so `BaseFlyingAnimalMixin` now does that for every bird species.
- Rooster, puffin, albatross, pelican and seagull now return no breed offspring, so spawn eggs cannot create babies for species without a baby model.
- The guinea fowl breeding override used the vanilla `Animal` signature, which `FlyingAnimalBreedGoal` never calls, so the multi-keet code was dead. It now overrides the `BaseFlyingAnimal` overload and marks every keet persistent.
- Hatched custom eggs mark the chick persistent in `EggEntityMixin`; this covers every bird egg added by the mod, not just guinea fowl.

## [1.3.4] 2026-11-24

- Now available for Minecraft 1.21.11.
- Birds now spawn during world generation and stay in the world, like vanilla animals.
- Leashed, tamed, bred and creature-netted birds no longer disappear after you leave and return.

### Developer notes

- Birds are registered in the CREATURE spawn group, so they spawn during world generation like vanilla animals.
- Leashed, tamed, bred and creature-netted birds are flagged persistent so the distance-despawn check does not remove them.

## [1.3.3] 2026-09-16

- Fix baby-ahh pelican

## [1.3.2] 2026-09-15

- Fixed a crash where the Puffin model couldn't load

## [1.3.1] 2026-09-13

- Fixed a mixin issue
