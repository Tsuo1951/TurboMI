# TurboMI

## About

TurboMI is a client-side optimization mod designed to improve
the performance of EMI, particularly in
large modpacks with thousands of items and recipes.

It focuses on reducing memory usage, minimizing unnecessary
allocations, improving rendering performance and accelerating
recipe loading.

## Features

### Memory Optimization

- Reduced memory overhead in recipe indexing.
- Deduplication of compatible immutable ingredient lists.
- Reduced temporary object allocations.

### Rendering Optimization

- Optimized batched item rendering.
- Elimination of unnecessary overlay rendering passes.
- Reduced CPU overhead during inventory rendering.

### Recipe Optimization

- Faster processing of simple ingredients.
- Reduced unnecessary collection creation.
- Optimized recipe ID indexing using FastUtil.

## Requirements

| Dependency | Version |
|------------|---------|
| Minecraft | 1.20.1 |
| Forge | 47.x |
| Java | 17 |
| EMI | 1.1.22 |

## Installation

1. Install Minecraft Forge.
2. Download and install EMI.
3. Place the TurboMI JAR into your mods folder.
4. Launch Minecraft.

TurboMI requires no additional configuration and only
needs to be installed on the client.

## Compatibility

TurboMI is currently developed for EMI 1.1.22.
Compatibility with newer versions is not guaranteed.

Performance improvements may vary depending on hardware,
modpack size and installed mods.

## Credits

- Tsuo1951 — Developer of TurboMI
- Emi — Creator of EMI (https://github.com/emilyploszaj/emi)

## License
Copyright © 2026 Tsuo1951. All Rights Reserved.
