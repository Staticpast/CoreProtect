[![](https://img.shields.io/github/v/release/Staticpast/CoreProtect?style=flat-square)](https://github.com/Staticpast/CoreProtect/releases/latest)
[![](https://img.shields.io/github/actions/workflow/status/Staticpast/CoreProtect/build.yml?branch=staticpast&style=flat-square)](https://github.com/Staticpast/CoreProtect/actions/workflows/build.yml)
[![](https://img.shields.io/badge/license-Artistic%202.0-blue?style=flat-square)](LICENSE)

# CoreProtect (Staticpast build)

CoreProtect is a data logging and anti-griefing plugin for Minecraft servers. It logs block, container, entity and player changes, and it can inspect, look up, roll back and restore them.

This is the Staticpast build of [CoreProtect Community Edition](https://github.com/PlayPro/CoreProtect). Staticpast maintains it for the [SuegoFaults](https://suegofaults.com) servers. It is an unofficial build. PlayPro and the CoreProtect team do not make or support it.

## How this build differs from upstream

The `staticpast` branch is an upstream release tag with a small set of patches. [STATICPAST.md](STATICPAST.md) lists each patch and why it exists. The main changes:

- Each release is a GitHub release with a JAR and its sha256 digest, built from the public source in this repository.
- When a new Minecraft version or a bug needs a fix before the next upstream release, the fix goes here first. Each such patch is in [STATICPAST.md](STATICPAST.md).
- It has current dependencies.
- The plugin version stays the upstream release number. The database is the same as upstream, so a server can move between this build and the upstream release of the same version.

## Download

Download `CoreProtect-<version>-staticpast.jar` from the [latest release](https://github.com/Staticpast/CoreProtect/releases/latest), and put it in the `plugins` folder of the server.

The first line of each release note gives the newest Minecraft version that the release accepts, as `Minecraft up to: <version>`.

## Requirements

- Minecraft 1.16.5 up to the version in the release note.
- Paper or Folia. Upstream also supports Spigot and other Bukkit servers. This build is tested only on Paper 26.3, 26.4 and 26.4.1.
- Java 11 or later. The Minecraft version can need a newer Java: Minecraft 26.x needs Java 25.

## Documentation

The upstream documentation applies to this build:

- [Commands](https://docs.coreprotect.net/commands/)
- [Permissions](https://docs.coreprotect.net/permissions/)
- [Configuration](https://docs.coreprotect.net/config/)
- [API](https://docs.coreprotect.net/api/)

The API is the API of the upstream release of the same version. A plugin that uses the API can compile against the upstream artifact:

```xml
<repository>
    <id>playpro-repo</id>
    <url>https://maven.playpro.com</url>
</repository>
```

```xml
<dependency>
    <groupId>net.coreprotect</groupId>
    <artifactId>coreprotect</artifactId>
    <version>25.0</version>
    <scope>provided</scope>
</dependency>
```

## Bug reports

Report a problem with this build in the [issues of this repository](https://github.com/Staticpast/CoreProtect/issues). Do not report it to upstream. If the problem is also in the upstream release, report it to [PlayPro/CoreProtect](https://github.com/PlayPro/CoreProtect/issues).

## Build

```bash
mvn package
```

The JAR is `target/CoreProtect-<version>.jar`. [STATICPAST.md](STATICPAST.md) describes how to follow upstream and how to make a release.

## Credits and licence

CoreProtect is by Intelli and the CoreProtect contributors. To support the original project, see [coreprotect.net](https://coreprotect.net) and its [Patreon](https://www.patreon.com/coreprotect).

CoreProtect is under the [Artistic License 2.0](LICENSE). This build is a Modified Version under that licence. [STATICPAST.md](STATICPAST.md) and the commit history document how it differs from the Standard Version, and the source of each release is public in this repository.
