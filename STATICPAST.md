# Staticpast build of CoreProtect

This fork builds CoreProtect for the SuegoFaults Minecraft server (https://suegofaults.com). The `staticpast` branch is the upstream release tag v25.0 plus the patches below.

## Patches on top of the upstream tag

- `pom.xml` `project.branch = staticpast`: CoreProtect disables itself when the branch is empty. The name must not contain `-dev`, because a `-dev` branch skips the database upgrade scripts.
- Dependencies: Paper API 26.4.1 build 73 (alpha), HikariCP 7.1.0, FastAsyncWorldEdit 2.16.3, AdvancedChestsAPI 3.3, and the newest Maven plugins. Only what changes the JAR or the compile moves. The test libraries and log4j stay at the versions of v25.0: the repository has no tests, and the JAR does not include log4j because the server gives it. The DuckDB and ClickHouse drivers stay at the versions of v25.0 (DuckDB 1.4.5.0, clickhouse-jdbc 0.10.0), because a new major or minor version can change the storage format or the protocol. `.github/dependabot.yml` ignores these libraries.
- Upstream fixes from `master` that v25.0 does not have:
  - `4e216f3d`: a partial item pickup logs the amount picked up, not the full stack.
  - `42207e9f`: a block formation that another plugin cancels is not logged.
  - `06ee3210`: a rollback removes an armor stand at its recorded block, also when it stands on a block lower than a full block, such as a slab or farmland.
  - `815f0a45`: `/co undo`, `/co apply` and `/co cancel` check the permission of the user.
  - `bcab2987`: a painting or item frame that an entity breaks is logged one time, not two times.
  - `d68a8a0a`: an armor stand swap logs one item, not the full stack. A swap between items of the same type is also logged.
  - `cfe78083`: a restored splash or lingering potion keeps its effects, and all dyed armor keeps its color.
  - `a017baf9`: a rollback restores the record in a jukebox.
  - `94a23ee2`: a rollback preview without a player does not change the world.
  - `ac3f7e4e`: block data with explicit states keeps these states when it is parsed.
  - `7f21dffe`: entity tracking is cleared after the death is logged, not before.
- Minecraft 26.4, a small version of upstream commit `61e0fab5`. Drop it when the base tag has that commit.
  - `ConfigHandler.LATEST_VERSION` 26.3 -> 26.4.1. Upstream pull request #1096 has the step to 26.4.1.
  - `Bukkit_v26_4`: icicles and ice crystals break with the block they are attached to.
  - Falling icicles and thrown ice balls are handled like pointed dripstone and snowballs.
  - Brittle ice that breaks is logged as `#brittle_ice`. Upstream also finds the player or mob that stood on it. That part needs code that v25.0 does not have.
- `README.md` describes this build: an unofficial build, how it differs from upstream, its releases and where to report bugs. It keeps the credits and the licence notice of upstream.
- No `.github/FUNDING.yml` or `.github/stale.yml`. They are for the upstream project.
- `.github/workflows/build.yml` builds the `staticpast` branch. Each action is pinned to a commit SHA, the token can only read, and the checkout keeps no credentials.
- `.github/dependabot.yml` opens weekly pull requests for the GitHub Actions SHAs and the Maven dependencies, except the libraries that the dependency patch above keeps at the versions of v25.0.

Keep one commit per patch. Then a rebase drops a patch that upstream already has, or you drop its commit.

The plugin version stays the upstream release number, so the database schema is the one upstream released.

## Patches that v25.0 made unnecessary

The 24.1 branch had these patches. v25.0 has them, so they are gone:

- `ConfigHandler.LATEST_VERSION` 26.2 -> 26.3.
- `Bukkit_v26_3`: red shrubs, shelf mushrooms and straw beds.
- Copper golem chest transfers on Paper 26.x (upstream commit `ac94648`, issue #1033).
- Collapsing scaffolding and vertical chains (upstream commit `926ffbf`, issue #1042).
- Separate ender chest transactions for each player (upstream commit `12b092c`, issue #1050).

v25.0 also has the fix for cushions on 26.3 (upstream commit `7582ab4`, issue #1023), which 24.1 could not take.

## Database

v25.0 upgrades a 24.1 database with the scripts `__2_25_0` to `__2_25_2`: new entity tables, new indexes and `rolled_back` columns. The upgrade is one-way. Make a backup before the first start of v25.0.

`database-type` is new in v25.0. A new install uses `duckdb`. A `config.yml` without the key keeps its engine: `use-mysql: true` gives `mysql`, else `sqlite`.

`plugin.yml` lists the DuckDB driver in `libraries`. Paper downloads it from Maven Central when it loads the plugin, also on a server that uses MySQL or SQLite, and keeps it in the server's `libraries` folder. The server needs access to Maven Central on the first start of v25.0.

## Follow upstream

```bash
git fetch upstream --tags
git rebase --onto <new upstream tag> <old upstream tag> staticpast
# Re-check each patch: drop it when upstream already has the fix.
```

Follow upstream release tags, not `master`: `master` can carry unreleased database changes.

## Build and release

```bash
mvn -q package
cp target/CoreProtect-<version>.jar CoreProtect-<version>-staticpast.jar
gh release create v<version>-staticpast.<n> CoreProtect-<version>-staticpast.jar \
  --target <full commit SHA> --title "<title>" --notes "Minecraft up to: <LATEST_VERSION>"
```

The first line of the release notes must be `Minecraft up to: <version>`, the same value as `LATEST_VERSION`. SuegoFaults reads it to know which Minecraft versions a release supports. The asset name ends in `-staticpast.jar`. GitHub gives each asset a sha256 digest, and SuegoFaults checks it.

SuegoFaults pulls the release asset with `mise run plugins:third-party` (`minecraft-config/third-party.toml`).
