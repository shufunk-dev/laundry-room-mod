# Laundry Room (v1.1.0)

A **Minecraft Java 26.3** Fabric mod (`0.20.1`) that turns armor repair into a cozy, roleplay-friendly **laundromat experience**!

## Features

### Core Laundromat
- **Detergent Vending Machine**: Spend XP levels (`1 XP Level = 1 Bottle`, with **Buy 1** and **Buy 5**) to dispense **Special Detergent**.
- **Washer Machine**:
  - Fill with **Water Buckets** (`1,000 mB` per bucket, max `4,000 mB`) with separate **Water Bucket Input** and stacking **Empty Bucket Output** slots.
  - Load **Special Detergent** (`100` per bottle, max `1,000`; `1` Soap = `2` Durability) with auto-refill between loads.
  - Wash up to **4 armor pieces at once** (vanilla or modded) in 3-second cycles until fully repaired, with a **3D spinning armor** drum animation.
- **Laundry Cart**: A 16-slot (4×4) rolling cart that visibly piles your items inside the basket as you load it up.

### Waiting Area & Audio (`v1.1.0`)
- **Folding Chair**: Stacks to 16; lay flat on the ground in piles up to 4, look up + right-click to unfold, right-click the seat to sit, or right-click the backrest to pick up.
- **Small & Large Folding Tables**: Square (`1×1`, 2 display slots) and Rectangle (`2×1`, 4 display slots, crafted from 2 Small Tables side-by-side). Stack to 4 when folded, unfold in-hand, and **Shift + Right-click** to display items right on top of the table!
- **Laundromat Radio (`Shu 101.1 WMCM`)**: Retro tabletop radio with **46 meme tracks** (25 comedic genre songs, 20 commercials, and the *Shu 101.1 WMCM* station ID).
- **Smart Speaker (`Shu 101.1 WMCM`)**: Modern tabletop speaker with **56 Suno tracks** (36 songs across 18 styles, 12 ads, and 8 station IDs) using separate shuffled queues and no back-to-back alternate takes.
- **80's CRT TV**: Woodgrain CRT television with rabbit-ear antennas that plays an upward-scrolling 80's soap opera when switched on.
- **Creative Tab**: Dedicated **Laundry Room** creative inventory tab.

## Build
Requires **JDK 25**:
```bash
./gradlew build
```
The compiled mod JAR is output to `build/libs/laundryroom-1.1.0.jar`.

## License
- **Code & Non-Audio Assets**: [MIT License](LICENSE) — free to use, study, and modify.
- **Smart Speaker Music, Ads & Station IDs** (`assets/laundryroom/sounds/smart_speaker/`): **All Rights Reserved** — © 2026 `shufunk-dev`. May not be altered, extracted, or redistributed without permission.
