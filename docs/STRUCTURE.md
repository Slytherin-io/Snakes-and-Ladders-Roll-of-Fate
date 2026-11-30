# Project Architecture & Structure Guide

This document provides a comprehensive overview of the technical architecture, domain packages, design patterns, and system flows implemented in **Snakes and Ladders: Roll of Fate**.

---

## 🏛️ High-Level Architecture (MVC Pattern)

The project adheres to a clean **Model-View-Controller (MVC)** architectural pattern built on top of **libGDX 1.13.1**:

```mermaid
flowchart TD
    subgraph View ["View Layer (screens & ui)"]
        MMS[MainMenuScreen]
        BS[BoardScreen]
        BTS[BattleScreen]
        HTPS[HowToPlayScreen]
        GSS[GameSummaryScreen]
        ESS[EndingStoryScreen]
        UIU[UIUtils & Assets]
    end

    subgraph Controller ["Controller / Systems Layer (systems & audio)"]
        AM[AudioManager]
        EM[EventManager & EventRepository]
        BSYS[BattleSystem]
        RT[RunTracker]
        DC[Dice Engine]
    end

    subgraph Model ["Model Layer (entities, board, items, skills)"]
        PL[Player & CharacterClass]
        SK[ClassSkill Polymorphic Family]
        BD[Board, Tiles, Landmarks & Archetypes]
        INV[Inventory & Single-Use Items]
        EN[Enemy & Boss States]
    end

    View -->|User Input & Events| Controller
    Controller -->|State Mutators & Rules| Model
    Model -->|Domain State & Signals| Controller
    Controller -->|Render State & Signals| View
```

---

## 📦 Package Layout & Class Responsibilities

All core game code resides under `core/src/main/java/io/github/snakes_and_ladders_roll_of_fate/`:

### 1. `audio/`
Manages ambient soundtracks, crossfading, volume attenuation, and tactile sound effects:
* **`AudioManager.java`**: Orchestrates looping ambient music (`music_act1` to `music_act5`, battle, boss, and epilogue tracks) and one-shot positional SFX with pitch variation to prevent acoustic fatigue.

### 2. `board/`
Encapsulates map data structures, two-pass generation algorithms, and tile mechanics:
* **`Board.java`**: Implements a 100-tile board generator using a two-pass algorithm enforcing safe milestone anchors (Tiles 1, 30, 70, 100), ladder elevation caps (10 max), escalating snake placement, anti-clustering gaps (>= 2 safe tiles between specials), and guaranteed Normal-tile landings (zero infinite loops).
* **`Tile.java`**: Abstract base class for all board nodes, tracking position, discovery status, and landmark tags.
* **`NormalTile.java`**: Safe ground stone tiles awarding discovery EXP and triggering ambient dilemmas.
* **`LadderTile.java`**: Ascending celestial rungs propelling the player forward via parabolic arcs.
* **`SnakeTile.java`**: Coiled serpent ambushes with archetype-stratified stats, loot drops, and slide descent penalties.
* **`TileLandmark.java`**: Enumerates discoverable points of interest: `SHRINE`, `MERCHANT`, `TREASURE`, `CROSSROADS`.
* **`SerpentArchetype.java`**: Enumerates tactical serpent behaviors: `VENOMOUS` (poison damage), `ARMORED` (regeneration), `SHADOW` (dodge and high crit).

### 3. `entities/`
Encapsulates living characters, stats, and leveling:
* **`Entity.java`**: Base model tracking core combat vitals (Health, Max Health, Attack, Defense, Position).
* **`Player.java`**: Tracks experience, level progression, inventory capacity, active buffs, and **independent cooldown counters** (`skillCooldown` for board, `combatSkillCooldown` for battle).
* **`Enemy.java`**: Model for wild serpents and boss adversaries (`The Pale Shepherd`, `The Dawn Warden`).
* **`CharacterClass.java`**: Defines base attributes, sprite assets, EXP bonuses, and class skills for the four playable archetypes (`CAT`, `TURTLE`, `FOX`, `RACCOON`).

### 4. `items/`
Encapsulates player inventory, item generation, and consumable relics:
* **`Item.java`**: Represents single-use consumable relics with 1 durability (`POTION`, `EQUIPMENT`, `UTILITY`, `CURSE`).
* **`Inventory.java`**: Enforces a strict 4-slot satchel capacity with slot indexing and validation.
* **`ItemGenerator.java`**: Procedural loot table generator producing act-appropriate equipment, potions, dice modifiers (Precision Boots, Loaded Golden Dice), and double-edged relics.
* **`ItemType.java`**: Enumerates item classifications.

### 5. `screens/`
The Scene2D rendering and user input layer:
* **`MainMenuScreen.java`**: Renders animated background video/fallback, game mode picker (Solo vs Pass & Play), player count stepper (2–4), and hero selection flow with duplicate locking.
* **`BoardScreen.java`**: Orchestrates 3-Act parallax environment scrolling, smooth stepping locomotion, dice rolling, event dilemma scrolls, satchel management, pursuer tracking, and transition to combat.
* **`BattleScreen.java`**: Turn-based combat arena featuring animated character sprites, visual slash arcs, hit sparks, radial shield pulses, damage numbers, and boss phase cutscenes.
* **`HowToPlayScreen.java`**: Comprehensive 8-slide instructional guide and quick-keys cheatsheet, accessible from the main menu and in-game pause menus.
* **`GameSummaryScreen.java`**: Post-expedition chronicle celebrating player accomplishments, party highlights, companion accolades, and detailed statistical breakdowns.
* **`EndingStoryScreen.java`**: Atmospheric storybook epilogue screen with Ken Burns slow-zoom slide transitions, narrative chapters, and dedicated looping soundtracks.

### 6. `skills/`
Polymorphic class skill architecture:
* **`ClassSkill.java`**: Abstract contract for hero skills specifying board execution, combat execution, board cooldown, combat cooldown, and UI icons.
* **`CatAgilitySkill.java`**: Lucky Paw (Guaranteed 6 roll) and Shadow Pounce (Guaranteed critical strike + miss immunity).
* **`TurtleShellSkill.java`**: Slow & Steady (Curse cleansing + 4-step safe march) and Iron Shell (Total invulnerability + Riposte reflect).
* **`FoxCunningSkill.java`**: Serpent Whisperer (+2 movement sprint up to 8 tiles + snake charm) and Vital Strike (Piercing critical hit formula).
* **`RaccoonScavengeSkill.java`**: Scrap Salvage (Free item scavenge or +15 HP triage heal) and Scavenge Strike (+10 HP on-hit heal + combat rations).

### 7. `systems/`
Core game controllers, combat resolution, and procedural event generation:
* **`BattleSystem.java`**: Pure headless combat controller calculating D20 rolls, attack damage, guarded mitigation, status ticks (Poison, Solar Burn), and multi-phase boss transitions.
* **`EventManager.java`**: Coordinates tile event selection, bad-luck protection, and ladder dilemma frequencies.
* **`EventRepository.java`**: Procedural generator for Merchant, Shrine, Snake, Ladder, Crossroads, and Treasure narrative dilemmas.
* **`EventStoryGenerator.java`**: Generates procedural act-stratified story titles and descriptions.
* **`Event.java` & `EventChoice.java`**: Models interactive decision forks with prerequisites (HP, EXP, Shields, Barter) and success/failure outcomes.
* **`RunTracker.java`**: Headless session analytics recorder tracking damage dealt, serpents slain, ladders climbed, tiles fallen, and assigning end-game superlatives.
* **`Dice.java`**: D6 and D20 dice rolling engine.

### 8. `ui/`
Shared UI utilities, asset paths, and rendering helpers:
* **`Assets.java`**: Centralized string path constants for textures, sounds, music, and fonts.
* **`UIUtils.java`**: Procedural 9-patch rounded rectangle generators, TrueType font builders, scale-hover effects, and keyboard navigation helpers.

---

## 🔄 Key System Workflows

### 1. Dual-Cooldown Skill Pipeline
```mermaid
sequenceDiagram
    participant User as Player / Input
    participant Player as Player.java
    participant Skill as ClassSkill (Polymorphic)
    participant Game as BoardScreen / BattleScreen

    User->>Game: Triggers Skill (Q / E / Hotkey 5)
    Game->>Player: getSkillCooldown()
    alt isInBattle() == false (Board Skill)
        Player-->>Game: Returns board skill cooldown (0 = READY)
        Game->>Skill: executeBoardSkill(player, board)
        Game->>Player: setSkillCooldown(skill.getBoardCooldown())
    else isInBattle() == true (Combat Skill)
        Player-->>Game: Returns combat skill cooldown (0 = READY)
        Game->>Skill: executeCombatSkill(battleSystem, player, enemy)
        Game->>Player: setSkillCooldown(skill.getCombatMaxCooldown())
    end
```

### 2. Snake Ambush & Interactive Spoils Swap
```mermaid
sequenceDiagram
    participant P as Player
    participant T as SnakeTile
    participant BS as BattleScreen
    participant BD as BoardScreen

    P->>T: Lands on Snake Tile
    T->>BS: Starts Serpent Encounter
    BS->>BS: Turn-based Combat Resolution
    alt Defeat or Flee
        BS->>BD: Slide down snake coils (-Tiles)
    else Victory
        BS->>T: Drop loot item
        alt Satchel has free slot (< 4)
            T->>P: Add loot directly to inventory
        else Satchel is Full (4/4)
            T->>T: Store in lastPendingLoot
            T->>BD: Return to Board
            BD->>P: Present Interactive Swap Prompt (Discard vs Decline)
        end
    end
```
