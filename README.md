# LatinFontFix

A Minecraft Forge 1.8.9 mod that forces Latin/ASCII characters (codepoints < 256) to always render using the default bitmap font regardless of the active language or unicode settings.

## Features

- Silently forces bitmap font rendering for all Latin/ASCII characters
- No configuration required
- No performance impact
- Compatible with other font mods

## Building

```bash
./gradlew build
```

The compiled jar will be in `build/libs/latinfontfix-1.0.0.jar`

## Installation

1. Install Minecraft Forge 1.8.9
2. Drop `latinfontfix-1.0.0.jar` into your mods folder
3. Launch Minecraft

## Technical Details

- **Minecraft Version:** 1.8.9
- **Forge Version:** 11.15.1.2318+
- **MCP Mappings:** stable_22

The mod uses reflection to intercept FontRenderer's unicode flag during render ticks, forcing bitmap rendering for Latin characters while preserving the original unicode setting for other characters.

## License

MIT
