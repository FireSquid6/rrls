# Remove Reloading Screen — Minecraft 26.4.1 Fabric port

**Attribution notice:** This unofficial FireSquid6 port modifies [Remove Reloading Screen](https://github.com/dima-dencep/rrls) by dima_dencep and contributors, based on upstream `dev` at `059cbed`. It is licensed under the [Open Software License 3.0](LICENSE).

This port targets the Minecraft Java **26.4.1** client with **Java 25** and **Fabric Loader 0.20.1**. Use [Fabric API 0.169.5+26.4.1](https://modrinth.com/mod/fabric-api/version/tqkeSlzt) for Fabric resource-loader integration. [Forge Config API Port 26.4.2](https://modrinth.com/mod/forge-config-api-port/version/SzVdWkgY) is optional and enables configuration; without it RRLS uses its built-in defaults. NeoForge is not built on this branch.

## Build and smoke-test

Run `./gradlew build` with JDK 25. Install `build/libs/rrls-5.3.0+mc.26.4.1.jar`, not the `-dev.jar`. The distributable includes the relocated Common Utils services library. Minecraft 26.4.1 loads official names directly, so the Fabric build uses Loom without remapping. Its texture manager now loads provider-backed handles on demand; RRLS preloads the title panorama when hiding the initial load so it doesn't try to upload inside a render pass.

For a manual regression check, launch a fresh Fabric client and reach the main menu. In Options → Resource Packs, enable a pack with an `assets/minecraft/lang/en_us.json` override for `options.title`. Return to Options: it should stay visible with the compact progress bar, then show the new title with the bar gone. The log should show the pack in `Reloading ResourceManager` and then `Overlay is removed!`, without a mixin or reload failure.
