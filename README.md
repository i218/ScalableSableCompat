# Scalable Sable Compatibility

A tiny NeoForge 1.21.1 mod that restores lighting on [Sable](https://github.com/ryanhcode/sable)
sub-levels (ships and other moving structures) when [ScalableLux](https://github.com/RelativityMC/ScalableLux)
is installed.

Without it, every block on a sub-level has light level 0 on the server as soon as ScalableLux
is present: glowstone does not glow, torches light nothing, and mobs treat the deck as pitch dark.

Upstream report: [ryanhcode/sable#1638](https://github.com/ryanhcode/sable/issues/1638).

## The cause

Sable 2.0.7 gives each sub-level plot its own light engine and decides which light layers it
gets by looking at the light engine of the level it lives in
(`dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot`):

```java
new LevelLightEngine(chunkSource, parentLightEngine.blockEngine != null, parentLightEngine.skyEngine != null)
```

ScalableLux replaces the level's light engine with its own implementation and leaves the vanilla
`blockEngine` and `skyEngine` fields `null`. The plot engine is then created with neither block
nor sky light, so all light on the sub-level reads 0.

## The fix

One mixin into that constructor. It takes the light layers from the dimension, the same way
vanilla does for a level: block light always, sky light when the dimension has it. With the
vanilla light engine the result is identical to what Sable creates on its own, so the mod changes
nothing when ScalableLux is not installed.

At server start the log shows whether the fix reached Sable:

```
[Scalable Sable Compatibility/]: Light fix applied to dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot (ScalableLux present)
```

If a future Sable version changes that constructor, the mod logs an error instead of crashing.

## Installation

1. Install Sable 2.0.7 or newer, ScalableLux and this mod.
2. **Allow Sable and ScalableLux to load together.** Sable 2.0.7 declares ScalableLux as
   incompatible in its `neoforge.mods.toml`. NeoForge checks that before any mod code runs,
   so no mod can lift it. NeoForge's own override does: add this to `config/fml.toml`
   (create the section if it is not there):

   ```toml
   [dependencyOverrides]
   sable = ["-scalablelux"]
   ```

   On a dedicated server this is `<server>/config/fml.toml`; for single player it is
   `config/fml.toml` in the game directory.

### Where to install it

| Setup | Install on |
|---|---|
| Dedicated server | the server; clients do not need it |
| Single player / LAN host | the client (it runs the integrated server) |

The fix only touches the server-side plot. The mod adds no blocks, items, packets or registry
entries, and its `displayTest` is `IGNORE_ALL_VERSION`, so a client without the mod joins a
server with it, and a client with it joins a server without it.

Sable is a required dependency: the game refuses to start if this mod is installed without it.
ScalableLux is optional; without it the mod does nothing visible.

## Tested

NeoForge 21.1.269, Sable 2.0.7, ScalableLux 0.3.0-alpha.0.8, C2ME 0.4.0-alpha.0.124, on a
dedicated server. A Sable platform of glowstone was spawned and the light level was read with a
`minecraft:location_check` predicate:

| Mods | On the platform | Above it | Sea lantern placed / removed |
|---|---|---|---|
| Sable | 15 | 14 | light updates |
| Sable + ScalableLux | 0 | 0 | stays 0 |
| Sable + ScalableLux + this mod | 15 | 14 | light updates |
| Sable + ScalableLux + C2ME + this mod | 15 | 14 | light updates |

Shaders: the mod changes no rendering code. It only fixes the light values the server computes
and sends for sub-level chunks; the client, Sodium and Iris use them like any other light data.
It has not been tested on a client with Iris and a shader pack.

Known, not verified by this mod: an old client crash when joining a world with Sable and
ScalableLux ([ryanhcode/sable#22](https://github.com/ryanhcode/sable/issues/22)) looks fixed in
the code of Sable 2.0.7, but this mod does not touch the client and was not tested on one with
ScalableLux.

## Building

Java 21.

```
./gradlew build
```

The jar is written to `build/libs/`.

## License

Copyright (c) 2026, Scalable Sable Compatibility contributors — [https://github.com/i218/ScalableSableCompat](https://github.com/i218/ScalableSableCompat)

All rights reserved.

BSD 3-Clause, see [LICENSE](LICENSE). The mod contains no code from Sable (PolyForm Shield 1.0.0) or
ScalableLux (LGPL-3.0-only); it only references a Sable class by name.
