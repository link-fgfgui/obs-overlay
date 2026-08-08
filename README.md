# OBS Overlay

Renders Minecraft's HUD elements into an overlay that is composited **after** OBS
captures the frame and **before** the frame is presented, so the HUD stays on
your screen but never reaches your stream.

- Streamer sees the HUD; viewers don't (when using the right capture source, see below).
- Per-component HUD toggling via config (`config/obs_overlay.json`), ModMenu (Fabric),
  the Settings screen (NeoForge), plus a public API for other mods.

## How it works

The game's present call is hooked and the overlay is drawn immediately before the
swap — the exact order that keeps it out of the capture:

| Platform | Hooked symbol(s) | Native hook library |
|---|---|---|
| Windows | `wglSwapBuffers` (`opengl32.dll`) | bundled MinHook (`MinHook.dll`) |
| Linux   | `glXSwapBuffers` / `glXSwapBuffersMscOML` (GLX) and `eglSwapBuffers` (EGL) | bundled `libMinHook.so` (funchook-based, see `src/native/linux`) |

On Linux the mod needs to run **after** the game's swap interposer, which is
exactly what obs-vkcapture gives us: its GL injector copies the back buffer to a
shared texture inside its interposed `glXSwapBuffers`/`eglSwapBuffers`, and our
hook sits on the same underlying real symbols, one layer deeper — so the overlay
is drawn after OBS has already picked its frame.

## Requirements

- Minecraft **1.21.4**, Fabric or NeoForge.
- **Windows** x64 / x86, with an OBS **Game Capture** source.
- **Linux** x86_64, with [obs-vkcapture](https://github.com/nowrep/obs-vkcapture)
  installed, and the game launched through its Game-Capture wrapper:

```sh
obs-gamecapture %command%    # general capture helper (GL + Vulkan)
# or, when only Vulkan capture is needed:
env OBS_VKCAPTURE=1 %command%
```

In OBS use a **Game Capture** (vkcapture) source so viewers don't see the HUD.

> **Why not window/screen capture on Linux?** Window/screen capture reads the
> composited pixels the local player sees — the HUD is always included and cannot
> be excluded afterwards. Only obs-vkcapture's Game-Capture source can pick up the
> frame *before* the overlay is drawn (its GL wrap grabs the back buffer first,
> our hook draws second). Overlay-on-screen capture is a platform limitation, not a bug.

## Limitations

- **Native Vulkan renderers** (VulkanMod) are not overlayed — the overlay pipeline
  is OpenGL, exactly the same constraint as on Windows.
- **aarch64 Linux** has no prebuilt `libMinHook.so` yet; on that arch the native
  hook refuses (build it with `src/native/linux` and add
  `lib/libMinHook.linux-aarch64.so` to enable).
- macOS is not supported.

## Building

Uses [Stonecutter](https://stonecutter.kikugie.dev) for one-source multi-loader
development:

```bash
./gradlew :1.21.4-fabric:build
./gradlew :1.21.4-neoforge:build
./gradlew buildAndCollect    # copies all jars into build/libs/
```

The Linux hook `.so` is prebuilt in `src/main/resources/lib/libMinHook.linux-x86_64.so`.
Rebuilding it needs `cmake` — see `src/native/linux/README.md`.

## License

MIT. The Linux `libMinHook.so` statically links
[funchook](https://github.com/kubo/funchook), licensed
[GPLv2+ with a linking exception](src/native/linux/LICENSE.funchook) that permits
distribution in or alongside independently-licensed modules.