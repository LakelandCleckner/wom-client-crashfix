# Weapons of Miracles Client Crash Fix

A tiny fix for crashes caused by three Weapons of Miracles skills.

## The problem

**Pain Anticipation**, **Latent Retribution** and **All Eyes On You** run code meant for the server on the player's own game too. Starting certain moves with one of them equipped, for example the double jump from Epic Fight's Phantom Ascent, crashed the game with a `ClassCastException` (`ClientLevel` to `ServerLevel`).

## The fix

On the client those three listeners are skipped. The server still runs them, so the skills keep working.

## Requirements

| | |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1 or newer 21.1.x |
| Epic Fight | 21.x for 1.21.1 |
| Weapons of Miracles | a 1.21.1 version |
| Where | **client**; it does no harm on a server |

The fix points at exact places inside Weapons of Miracles. After an update of that mod it may stop matching. It then does nothing, and the crash can come back.

## Building

You need Java 21 and an internet connection.

```
./gradlew build
```

On Windows use `gradlew.bat build`. The jar ends up in `build/libs/wom_painanticipation_fix-1.0.1.jar`.

## Credits

Made by [LakelandCleckner](https://github.com/LakelandCleckner).

This is an unofficial fix. The mods it is for:

- [Weapons of Miracles](https://modrinth.com/mod/weapons-of-miracles) by reascer
- [Epic Fight](https://modrinth.com/mod/epic-fight) by yesman1058 and the Epic Fight team
- [NeoForge](https://neoforged.net) by the NeoForged team

All of them belong to their authors. None of their code or files is included here, and this project is not affiliated with or endorsed by them.

## License

[MIT](LICENSE)
