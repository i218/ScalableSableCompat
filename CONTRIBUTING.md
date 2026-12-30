# Contributing

Thanks for your interest. This mod does one thing: it gives Sable sub-level plots the light layers
they need when ScalableLux replaces the light engine. Changes that keep it that small are the
easiest to accept.

## Reporting a problem

Open an issue and include:

- the versions of NeoForge, Sable, ScalableLux and this mod;
- other mods that touch lighting or chunk loading (for example C2ME);
- whether it happens on a dedicated server or in single player;
- the line this mod writes to the log at server start (`Light fix applied ...` or
  `Light fix NOT applied ...`);
- `logs/latest.log`, or a crash report, from the side where the problem shows.

Problems that also happen without this mod belong to
[Sable](https://github.com/ryanhcode/sable/issues) or
[ScalableLux](https://github.com/RelativityMC/ScalableLux/issues).

## Building

Java 21 is required.

```
./gradlew build
```

The jar is written to `build/libs/`.

## Pull requests

- Keep a pull request to one change, and describe what it fixes and how you tested it.
- Test on a dedicated server with Sable and ScalableLux; for lighting changes, check the light
  level on a sub-level before and after.
- Commit messages follow [Conventional Commits](https://www.conventionalcommits.org/)
  (`fix: ...`, `feat: ...`, `docs: ...`).
- Add an entry to `CHANGELOG.md` under an `Unreleased` heading.
- The mod has no content, no packets and no hard dependency beyond Sable; please keep it that way.

## License

By contributing, you agree that your contribution is licensed under the
[BSD 3-Clause License](LICENSE) of this project.
