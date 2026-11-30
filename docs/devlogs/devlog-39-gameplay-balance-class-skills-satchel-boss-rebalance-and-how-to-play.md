# Devlog 39: Comprehensive Gameplay Balance Overhaul, Class Skills & Cooldown Separation, Satchel Single-Use Architecture, Boss Rebalancing & How-To-Play Guide Integration

* **Date:** November 30, 2026
* **Authors:** John Calvin D. Samson (Project Leader) & John Emmanuel Q. Seda (Lead Programmer)
* **Sprint / Milestone:** Week 7 - Gameplay Balance Overhaul, Class Cooldown System, Boss Rebalancing & How-To-Play Guide Integration
* **Branch:** `feat/board-adventure-screen`

---

## Objectives
- **Hero Class Skills & Cooldown Overhaul**: Give players immediate agency by making all class skills start READY on Turn 1 (0 cooldown), splitting board skill cooldowns and combat skill cooldowns so exploration abilities never starve combat toolkits, and tuning individual class durations and effects.
- **Satchel Management, Single-Use Relics & Curse Purification**: Formalize all equipment as 1-use tactical wards, implement an in-game `DROP` option for satchel management, present an interactive swap prompt when winning snake battles with a full bag, enforce shield requirements on event choices, and provide a sacred font purification choice at procedural shrines to cleanse cursed items.
- **Boss Rebalancing (The Pale Shepherd & The Dawn Warden)**: Scale The Pale Shepherd dynamically across Acts while eliminating stat-farming loops and replacing the forward leap on escape with a -15 HP desperate flight penalty. Rebalance The Dawn Warden stats (Phase 1: 90 HP, Phase 2: 110 HP), jump directly to buff selection on skip intro, add real-time Solar Burn status pills, and surface clear Defend tips to extinguish burn damage.
- **How-To-Play Screen Integration & In-Game Access**: Align Seda's newly pushed `HowToPlayScreen` with the active mechanics across all 8 slides and Quick Keys while maintaining narrative mystery ("The Quiet Watcher" / "The Summit Guardian"), and wire in-game pause menu access from both `BoardScreen` and `BattleScreen`.
- **Comprehensive Regression Verification**: Update test assertions and run the full suite (`testBugFixes`, `testClassSkills`, `testInventory`, `testBoard`, and `build`) to guarantee zero regressions.

---

## Work Completed

### 1. Hero Class Skills & Independent Cooldown Architecture ([ClassSkill.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/skills/ClassSkill.java), [Player.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/entities/Player.java), [BoardScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BoardScreen.java), [BattleScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BattleScreen.java))
- **Ready on Turn 1**: All character skills initialize with cooldown `0` at game start and battle start, allowing immediate strategic play without an artificial warm-up delay.
- **Independent Cooldown Tracking**:
  - Split player cooldown tracking into `skillCooldown` (board) and `combatSkillCooldown` (combat).
  - `Player.java` dynamically routes `getSkillCooldown()`, `setSkillCooldown()`, and `decrementSkillCooldown()` through `isInBattle()`, ensuring that using a utility skill on the board does not penalize combat readiness, nor does fighting lock out board traversal skills.
- **Class-Specific Tuning & Formulas**:
  - Added `getCombatMaxCooldown()` default method to `ClassSkill.java`.
  - **Cat (`Lucky Paw` / `Shadow Pounce`)**: Board CD 5 turns (Guaranteed 6 roll) | Combat CD 4 turns (Guaranteed critical hit + miss immunity).
  - **Turtle (`Slow & Steady` / `Iron Shell`)**: Board CD 5 turns (Curse cleanse + 4-step safe march) | Combat CD 4 turns (Complete invulnerability + Riposte reflect).
  - **Fox (`Serpent Whisperer` / `Vital Strike`)**: Board CD 4 turns (+2 movement sprint up to 8 tiles + snake charm) | Combat CD 3 turns (Critical hit formula `Math.max(2, baseDmg * 2 + 5)`). Removed the clamping in `BoardScreen.java` so a Fox rolling a 6 with sprint can reach 8 tiles.
  - **Raccoon (`Scrap Salvage` / `Scavenge Strike`)**: Board CD 4 turns (Scavenge relic or +15 HP heal fallback when full) | Combat CD 3 turns (`Scavenge Strike` heals +10 HP directly on hit + awards combat rations on kill).
- **Bug Fix**: Fixed duplicate skill execution in `BattleScreen.java` where triggering the skill button via mouse click fired both on-click and key-up listeners simultaneously.

---

### 2. Satchel Management, Single-Use Relics & Curse Purification ([CharacterClass.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/entities/CharacterClass.java), [SnakeTile.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/board/SnakeTile.java), [EventChoice.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/systems/EventChoice.java), [EventRepository.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/systems/EventRepository.java), [ItemGenerator.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/items/ItemGenerator.java))
- **1-Use Relic Durability**: Equipment durability is standardized to 1, clarifying equipment as consumable battle warded items (`"+3 DEF (Ready for battle & ward)"` / `"+3 ATK (Ready for next battle)"`).
- **Satchel Drop Button**: Added a dedicated `DROP` button in `BoardScreen` inventory view to let players discard unwanted non-curse items at any time.
- **Snake Victory Swap Prompt**: When the player wins a serpent battle with a full satchel, `SnakeTile` preserves the dropped loot as `lastPendingLoot`, and `BoardScreen` launches `showItemSwapPrompt()` allowing the player to swap an existing item or decline the spoils.
- **Shield Requirement Validation**: Enhanced `EventChoice.java` to check for active shields or defensive relics (`hasShieldOrDefensiveRelic()`) when narrative choices mention shields, consuming 1 durability from the shield rather than generic items.
- **Shrine Curse Purification**: Added a procedural 4th dilemma choice (`createCleanseCurseChoice`) at sanctuaries that allows players burdened with curses to offer EXP to purify their satchel.
- **Renamed Items**: Renamed `Heavy Lead Boots` to `Precision Boots` (`"Caps your next dice roll at 2 max (Tactical precision)"`) to better reflect its deliberate tactical utility.

---

### 3. Boss Encounters Rebalancing ([BoardScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BoardScreen.java), [BattleSystem.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/systems/BattleSystem.java), [BattleScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BattleScreen.java), [GameSummaryScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/GameSummaryScreen.java))
- **The Pale Shepherd (The Quiet Watcher)**:
  - Eliminated duplicate pre-battle dialogue boxes on the board.
  - Dynamically scaled Shepherd stats by Act (`HP: 20 + act * 15`, `ATK: 2 + act * 3`, `DEF: 1 + act`).
  - Removed stat-farming rewards (+100 EXP, +10 Max HP, +1 ATK).
  - Rebalanced Escape: Fleeing inflicts a -15 HP desperate flight penalty and pauses the Shepherd for 1 round (no free +3 forward leap).
- **The Dawn Warden (Summit Trial)**:
  - Rebalanced stats to ensure a challenging yet beatable climax:
    - Phase 1: 90 HP, 12 ATK, 5 DEF.
    - Phase 2: 110 HP, 14 ATK, 7 DEF.
  - "Skip Intro" button now jumps directly to Beat 3 buff selection.
  - Added real-time HUD status pills (`[SOLAR BURN 2T]` / `[POISON 3T]`) on the player HP bar.
  - Updated `DEFEND` button and defeat cards to clearly state that defending halves incoming damage and instantly extinguishes Solar Burn.
  - Standardized defeat headers across `BattleScreen` and `GameSummaryScreen` to `"DEFEAT — FALLEN AT THE SUMMIT"`.

---

### 4. How-To-Play Guide & In-Game Pause Access ([HowToPlayScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/HowToPlayScreen.java), [BoardScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BoardScreen.java), [BattleScreen.java](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/screens/BattleScreen.java))
- **Instructional Content Alignment**:
  - Aligned all 8 guide slides with active gameplay mechanics: Turn 1 ready skills, dual skill sets (board + combat), single-use relics, full bag swap mechanics, shield deflection, and dousing Solar Burn.
  - Preserved atmospheric narrative tone by masking boss names as "The Quiet Watcher" and "The Summit Guardian" to eliminate narrative spoilers.
- **In-Game Accessibility**:
  - Added support for `previousScreen` constructor in `HowToPlayScreen` so players can open the guide mid-game and resume seamlessly.
  - Added `"HOW TO PLAY"` buttons in the pause menus of both `BoardScreen` and `BattleScreen`.

---

## Verification
Ran all verification suites via Gradle (`BypassSandbox: true`):
- **`:core:testBugFixes`**: **PASSED** (11/11 tests passed, verifying landing detection, pursuer anti-overshoot, void interception, scramble escape -15 HP, snake slaying stat mastery, and Phase 2 Dawn Warden 110 HP / 14 ATK / 7 DEF ascension).
- **`:core:testClassSkills`**: **PASSED** (9/9 tests passed, verifying polymorphic class assignment, 0 cooldown ready state on Turn 1, turn decrementing, and specific class skill actions).
- **`:core:testInventory`**: **PASSED** (23/23 tests passed, verifying single-use durability, interactive full-bag swap, merchant barter, shrine curse purification, and double-edged relics).
- **`:core:testBoard`**: **PASSED** (1,000 two-pass board generation simulations passed with zero invariant violations).
- **`./gradlew build`**: **BUILD SUCCESSFUL** across all project modules.
