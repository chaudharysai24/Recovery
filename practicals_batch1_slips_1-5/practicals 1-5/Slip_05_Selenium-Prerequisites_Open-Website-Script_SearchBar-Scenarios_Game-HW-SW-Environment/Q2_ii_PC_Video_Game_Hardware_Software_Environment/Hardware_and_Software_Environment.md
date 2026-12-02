# Hardware and Software Environment – Testing a High-End PC Video Game

## 1. Hardware Environment
| Component | Recommended (high-end) test machine | Minimum / low-end machine (also tested) |
|---|---|---|
| Processor | Intel Core i9 / AMD Ryzen 9 (8+ cores, 5 GHz boost) or newer | Intel Core i5 / Ryzen 5 (6 cores) |
| Graphics (GPU) | NVIDIA GeForce RTX 4080/4090 (16–24 GB VRAM) or newer; AMD Radeon RX 7900 XT/XTX | GTX 1660 / RX 580 class (4–6 GB VRAM) |
| Memory (RAM) | 32 GB DDR5 | 16 GB DDR4 |
| Storage | 1–2 TB NVMe SSD (≥ 150 GB free) | 500 GB SATA SSD |
| Display | 4K 144 Hz monitor (G-Sync/FreeSync); also 1080p 60 Hz | 1080p 60 Hz |
| Input devices | Gaming keyboard & mouse, Xbox/PlayStation controller, optional VR headset | Standard keyboard/mouse |
| Audio | Stereo headset / 5.1 surround | Built-in speakers |
| Network | Wired Ethernet ≥ 100 Mbps (and Wi-Fi) for online/multiplayer tests | Broadband / Wi-Fi |
| Cooling / PSU | Liquid/air cooling, 850 W+ PSU – to test thermal throttling | – |

## 2. Software Environment
| Item | Specification |
|---|---|
| Operating System | Windows 11 64-bit (latest build); Windows 10 64-bit for backward compatibility (if supported) |
| Graphics APIs | DirectX 12 (and DX11), Vulkan |
| Graphics drivers | Latest NVIDIA Game Ready / AMD Adrenalin drivers (plus one previous version) |
| Runtime libraries | Visual C++ Redistributables, .NET Framework, DirectX runtime |
| Platform / launcher | Steam, Epic Games Launcher (or the publisher's launcher) |
| Browser (if applicable) | Chrome / Edge – only for launcher login, web store, online accounts and web-based leaderboards |
| Antivirus / background | Windows Defender enabled – to test false positives & performance impact |

## 3. Supporting Software & Tools
| Purpose | Tools |
|---|---|
| Defect & test management | Jira / Bugzilla, TestRail, Excel |
| Performance monitoring (FPS, CPU/GPU load, temperature) | MSI Afterburner + RTSS, HWiNFO, GPU-Z, Windows Task Manager |
| Graphics debugging / profiling | RenderDoc, NVIDIA Nsight, PIX; Unity/Unreal profiler |
| Screen/video capture for bug evidence | OBS Studio, Xbox Game Bar |
| Network testing | Wireshark, Clumsy (latency/packet-loss simulation) |
| Version control & builds | Git, Perforce, CI build server |
| Automation | Python + Selenium (launcher/web portals), AutoIt/AirTest for UI automation |
| Communication | Slack / Teams |

## 4. Configuration Notes
- Test on multiple graphics settings (Low/Medium/High/Ultra) and resolutions (1080p, 1440p, 4K).
- Use clean OS images (re-imaged between builds) to avoid environment contamination.
- Record exact driver, OS build and game build numbers in every defect report.
