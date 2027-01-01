

## License

Copyright (c) 2026, Scalable Sable Compatibility contributors — [https://github.com/i218/ScalableSableCompat](https://github.com/i218/ScalableSableCompat)

All rights reserved.

Licensed under the [BSD 3-Clause License](https://github.com/i218/ScalableSableCompat/blob/main/LICENSE).

<!-- Draft listing text for Modrinth and CurseForge. Not published yet. -->

# Scalable Sable Compatibility

Restores lighting on **Sable** ships and other sub-levels when **ScalableLux** is installed.

With ScalableLux, every block on a Sable sub-level has light level 0 on the server: glowstone
does not glow, torches light nothing, and the deck counts as pitch dark for mob spawning.
This mod fixes that with a single mixin and does nothing else.

## Why it happens

Sable creates the light engine of each sub-level with the same light layers as the level's
light engine. ScalableLux replaces that engine and leaves the vanilla layer fields empty, so the
sub-level gets no block light and no sky light. This mod takes the layers from the dimension
instead, the same way vanilla does. Reported upstream as
[sable#1638](https://github.com/ryanhcode/sable/issues/1638).

## Required setup

Sable 2.0.7 marks ScalableLux as incompatible, and NeoForge refuses to start until that is
overridden. Add this to `config/fml.toml`:

```toml
[dependencyOverrides]
sable = ["-scalablelux"]
```

## Details

- NeoForge 1.21.1, Sable 2.0.7 or newer. ScalableLux optional (without it the mod changes nothing).
- Dedicated server: install on the server only. Single player: install on the client.
- No content, no packets: clients without the mod can join a server with it.
- Tested with ScalableLux 0.3.0-alpha.0.8 and with C2ME.
- Logs one line at server start saying whether the fix was applied.

Source and issues: https://github.com/i218/ScalableSableCompat · License: BSD-3-Clause

<!--
Listing fields:
  Name: Scalable Sable Compatibility
  Slug: scalable-sable-compat
  Summary (Modrinth, <=256 chars): Restores lighting on Sable ships and sub-levels when ScalableLux is installed.
  Categories: Utility, Optimization (compatibility)
  Environment: server required, client optional (client required for single player)
  Loader: NeoForge · Game version: 1.21.1
  Dependencies: Sable (required), ScalableLux (optional)
  License: BSD-3-Clause
-->
