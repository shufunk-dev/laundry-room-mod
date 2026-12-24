# Laundry Room Mod

A **Minecraft Java 26.3** Fabric mod (`0.20.1`) that turns armor repair into a laundromat experience!

## Features
- **Detergent Vending Machine**: Spend XP levels (`1 XP Level = 1 Bottle`, or `Buy 5`) to dispense **Special Detergent**.
- **Washer Machine**:
  - Fill with **Water Buckets** (`1000 mB` per bucket, max `4000 mB`; empty buckets stack in their own output slot).
  - Load **Special Detergent** (`100` per bottle, max `1000`; `1` Soap = `2` Durability).
  - Wash up to **4 armor pieces at once** (vanilla or modded) in 3-second cycles until fully repaired, with a **3D spinning armor** drum animation.
- **Laundry Cart**: A 16-slot (4x4) rolling cart that visibly piles your items inside the basket as you load it up.

## Build
Requires **JDK 25**:
```bash
./gradlew build
```
The compiled mod JAR is output to `build/libs/laundryroom-1.0.0.jar`.
