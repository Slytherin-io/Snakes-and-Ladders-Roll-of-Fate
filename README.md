# Snakes and Ladders: Roll of Fate

> A turn-based fantasy RPG roguelite built on classic Snakes and Ladders. Navigate an unpredictable 100-tile mountain trail through tactical dice manipulation, dual-mode class skills, single-use relics, narrative dilemmas, an encroaching reaper pursuer, and a climactic two-phase summit trial.

---

## 🐍 Team Slytherin
* **John Calvin D. Samson** — Project Leader & Documentation Head
* **John Emmanuel Q. Seda** — Lead Systems Developer & Programmer
* **Dorothy Anne R. Domanico** — Lead Designer & Asset Developer

---

## 🎮 Key Features

### 1. Four Animal Hero Archetypes
Each hero features tailored base stats, unique starting equipment, and **two distinct abilities** that start **READY on Turn 1** on independent board and combat cooldowns:
* **The Cat (Lucky Paw / Shadow Pounce)**: Guarantees a roll of 6 on the board; unleashes guaranteed critical hits with miss immunity in battle *(Board CD: 5, Combat CD: 4)*.
* **The Turtle (Slow & Steady / Iron Shell)**: Cleanses curses and initiates an immutable 4-step safe march; gains invulnerability and damage-reflecting Riposte in battle *(Board CD: 5, Combat CD: 4)*.
* **The Fox (Serpent Whisperer / Vital Strike)**: Gains a +2 sprint (up to 8 tiles) and charms serpents into forward slides; delivers high-critical Vital Strikes in combat *(Board CD: 4, Combat CD: 3)*.
* **The Raccoon (Scrap Salvage / Scavenge Strike)**: Scavenges relics or triage heals on the board; heals +10 HP on hit and gathers combat rations on kill in battle *(Board CD: 4, Combat CD: 3)*.

### 2. Tri-Act Mountain Progression
Ascend from the lowlands to the heavens across 100 uniquely generated stones:
* **Act I: The Emerald Forest (Tiles 1–30)**: Misty moss canopies, introductory encounters, ancient shrines, and the Act I Sanctuary checkpoint.
* **Act II: The Deep Caverns (Tiles 31–70)**: Subterranean sapphire abysses, cunning serpents, dangerous cave crossroads, and the Abyss Gate.
* **Act III: The Crimson Summit (Tiles 71–100)**: Blood-moon twilight cliffs, perilous coil traps, and the final climb to the Throne of Fate.

### 3. Tactical Satchel & Single-Use Relics
* **Consumable Equipment**: Weapons and shields provide single-use, high-impact tactical buffs (+3 DEF / +3 ATK) and hazard deflection.
* **Dynamic Inventory Management**: Dedicated in-satchel item dropping, interactive victory item-swap prompts when full, and sacred font purification at procedural shrines to cleanse cursed hexes.
* **Utility Relics**: Precision Boots, Loaded Golden Dice, Snake Charmer's Flutes, and Elixirs of Vitality.

### 4. Dynamic Pursuer: The Pale Shepherd
A sorrowful, quiet watcher walks the path behind lagging adventurers. Falling behind triggers atmospheric pre-battle confrontations and high-stakes mortal duels. Escaping inflicts a -15 HP desperate flight penalty while pausing pursuit.

### 5. The Summit Trial: The Dawn Warden
Tile 100 triggers a two-phase climatic trial against the summit guardian:
* **Phase 1**: Celestial Judgment (90 HP, 12 ATK, 5 DEF).
* **Phase 2**: Solar Ascension (110 HP, 14 ATK, 7 DEF) with burning Solar Burn mechanics. Defending halves incoming blows and immediately extinguishes solar flames.

### 6. Solo & Local Pass-and-Play
* **Single Player**: Intimate solo journey with tailored personal victory and rest epilogues.
* **Pass & Play (2–4 Players)**: Full fellowship support with turn-by-turn passing, companion recognition cards, and multi-hero accolades.

---

## ⌨️ Controls & Keyboard Shortcuts

| Context | Action | Primary Key | Alternate Keys |
| :--- | :--- | :--- | :--- |
| **Board** | Roll Dice | `SPACE` | `R`, `ENTER` |
| **Board** | Use Class Skill | `Q` | `E` |
| **Board** | Open Satchel (Inventory) | `I` | `TAB` |
| **Board** | Pause Game | `P` | `ESC` |
| **Board / Modals** | Select Choice / Slot | `1` – `9` | `UP` / `DOWN`, `CLICK` |
| **Board / Modals** | Confirm / Advance | `ENTER` | `SPACE` |
| **Board / Modals** | Cancel / Close / Back | `ESC` | `BACKSPACE` |
| **Combat** | Basic Attack | `1` | `A` + `ENTER` |
| **Combat** | Defend (Extinguishes Burn) | `2` | `D` + `ENTER` |
| **Combat** | Use Combat Item | `3` | `I` |
| **Combat** | Flee / Escape | `4` | — |
| **Combat** | Unleash Combat Skill | `5` | `Q` |
| **Epilogue** | Next Slide / Skip | `SPACE` | `ENTER`, `D`, `RIGHT ARROW` |
| **Epilogue** | Previous Slide | `A` | `LEFT ARROW` |

---

## 🚀 How to Run Locally

### Prerequisites
* **Java Development Kit (JDK)**: Version 8, 11, or 17+ installed and configured on your `PATH`.
* **Git**: To clone the repository.

### Run Desktop Game (LWJGL 3)
Clone the repository and launch via the Gradle wrapper:

```bash
# Clone repository
git clone https://github.com/Slytherin-io/Snakes-and-Ladders-Roll-of-Fate.git
cd Snakes-and-Ladders-Roll-of-Fate

# Run Desktop Application (Windows)
gradlew lwjgl3:run

# Run Desktop Application (macOS / Linux)
./gradlew lwjgl3:run
```

---

## 🧪 Verification & Test Suites

The project features a dedicated regression verification suite validating game balance, class skills, inventory mechanics, and board generation invariants:

```bash
# Run Bug Fix & Combat Ascension Verification (11 Tests)
./gradlew :core:testBugFixes

# Run Polymorphic Class Skills & Cooldown Tests (9 Tests)
./gradlew :core:testClassSkills

# Run Inventory, Merchant Barter, and Curse Purification Tests (23 Tests)
./gradlew :core:testInventory

# Run 1,000-Run Procedural Board Generation Invariant Simulation
./gradlew :core:testBoard

# Full Project Build
./gradlew build
```

---

## 📁 Repository Structure

```text
Snakes-and-Ladders-Roll-of-Fate/
├── assets/                  # High-resolution audio, custom fonts, UI skins, and sprites
│   ├── audio/music/         # Act soundtracks (Acts 1-5, combat, boss, menu)
│   ├── audio/sfx/           # Tactile UI, combat, and locomotion sound effects
│   ├── img/                 # Character spritesheets, parallax sheets, endings, items
│   └── ui/                  # Fredoka TrueType fonts and Scene2D UI skins
├── core/                    # Platform-independent game engine (libGDX)
│   └── src/main/java/.../   # MVC domain packages (screens, board, entities, skills, systems, items, audio, ui)
├── docs/                    # Project documentation, structure guides, and devlogs
│   ├── devlogs/             # 39 sequential sprint developer logs (devlog-01 to devlog-39)
│   ├── CONTRIBUTING.md      # Team collaboration and branching guidelines
│   └── STRUCTURE.md         # Comprehensive architectural reference
├── lwjgl3/                  # Desktop launcher configuration (1920x1080 canvas, windowing)
├── build.gradle             # Multi-project Gradle build configuration
└── settings.gradle          # Module definitions (:core, :lwjgl3)
```

For an in-depth breakdown of classes, design patterns, and package responsibilities, see [docs/STRUCTURE.md](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/docs/STRUCTURE.md).

---

## 📜 Devlog Chronicle
All major architectural milestones, system implementations, and balance overhauls are documented in the [docs/devlogs/](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/docs/devlogs/) directory:
* [Devlog 39: Comprehensive Gameplay Balance Overhaul, Class Skills & Cooldown Separation, Satchel Single-Use Architecture, Boss Rebalancing & How-To-Play Guide Integration](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/docs/devlogs/devlog-39-gameplay-balance-class-skills-satchel-boss-rebalance-and-how-to-play.md)
* [Devlog 38: Seamless Board Parallax Reconstruction, Full Keyboard Accessibility & Epilogue Audio/Pacing Polish](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/docs/devlogs/devlog-38-parallax-background-keyboard-accessibility-and-epilogue-refinement.md)
* [Devlog 37: Tri-Act Serpents, Combat Grounding, Board Landmarks & Narrative Epilogue](file:///c:/Users/John%20Calvin/Documents/DevJourn/Snakes-and-Ladders-Roll-of-Fate/docs/devlogs/devlog-37-tri-act-serpents-combat-grounding-board-landmarks-and-narrative-epilogue.md)
* *(Refer to the `docs/devlogs/` directory for full history from Devlog 01 to 36)*
