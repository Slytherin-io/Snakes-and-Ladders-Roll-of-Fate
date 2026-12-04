<div align="center">

<img src="assets/img/title_banner.gif" alt="Snakes and Ladders: Roll of Fate" width="80%" />

<h3><em>"Every roll writes a story. Every step changes your fate."</em></h3>

<p>
  <img src="https://img.shields.io/badge/Version-1.0.0-2A2E2A?style=for-the-badge&labelColor=1A1D1A" alt="Version 1.0.0" />
  <img src="https://img.shields.io/badge/Java-8%2B-2E5A36?style=for-the-badge&logo=openjdk&logoColor=F5ECD7&labelColor=1A1D1A" alt="Java 8+" />
  <img src="https://img.shields.io/badge/libGDX-1.14.2-2A2E2A?style=for-the-badge&labelColor=1A1D1A" alt="libGDX 1.14.2" />
  <img src="https://img.shields.io/badge/LWJGL-3.4.3-2A2E2A?style=for-the-badge&labelColor=1A1D1A" alt="LWJGL 3.4.3" />
</p>

<p><sub><strong>
  <a href="#prologue">PROLOGUE</a> &ensp;&middot;&ensp;
  <a href="#call-to-ascend">PREMISE</a> &ensp;&middot;&ensp;
  <a href="#travelers-dossier">HEROES</a> &ensp;&middot;&ensp;
  <a href="#laws-of-fate">FEATURES</a> &ensp;&middot;&ensp;
  <a href="#artificers-ledger">OOP &amp; STACK</a> &ensp;&middot;&ensp;
  <a href="#setting-forth">RUN</a> &ensp;&middot;&ensp;
  <a href="#visual-chronicle">GALLERY</a> &ensp;&middot;&ensp;
  <a href="#uncharted-horizons">ROADMAP</a> &ensp;&middot;&ensp;
  <a href="#fellowship-scribes">FELLOWSHIP</a>
</strong></sub></p>

</div>

<hr />

<a id="prologue"></a>
<h2><img src="assets/img/item_scroll.png" width="22" align="absmiddle" />&nbsp; I &middot; T H E &nbsp; P R O L O G U E</h2>
<p><sub><em>Project Description</em></sub></p>

<p style="border: solid 1px; padding: 15px">
<strong>Snakes and Ladders: Roll of Fate</strong> is a Java game that reimagines classic 100-tile Snakes and Ladders as a turn-based RPG adventure. Instead of relying only on luck, every dice roll, random event, battle, and choice shapes your journey—playable <strong>Solo</strong> or with <strong>2–4 Players</strong> on one device.
</p>

<a id="call-to-ascend"></a>
<h2><img src="assets/img/item_torch.png" width="22" align="absmiddle" />&nbsp; II &middot; T H E &nbsp; C A L L &nbsp; T O &nbsp; A S C E N D</h2>
<p><sub><em>Problem Addressed, Project Objectives &amp; Target Users</em></sub></p>

<table>
  <thead>
    <tr>
      <th width="50%" ><div align="center">Problem Being Addressed</div></th>
      <th width="50%"><div align="center">Project Objectives</div></th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td valign="top">
        In life, facing uncertain situations can feel overwhelming when outcomes aren't guaranteed. Traditional Snakes &amp; Ladders mirrors pure luck&mdash;players only roll and move with no real choices, strategy, or ways to recover from setbacks.
      </td>
      <td valign="top">
        &bull; Turn classic Snakes &amp; Ladders into a replayable RPG with meaningful choices.<br />
        &bull; Show how decisions affect your health, items, and progress.<br />
        &bull; Encourage players to adapt to surprises, battles, and setbacks.
      </td>
    </tr>
  </tbody>
</table>

<table>
  <thead>
    <th colspan="3"><div align="center">T A R G E T &nbsp; U S E R S</div></th>
    <tr>
      <th width="33%"><div align="center">Young Adults</div></th>
      <th width="33%"><div align="center">Casual Gamers</div></th>
      <th width="34%"><div align="center">RPG &amp; Strategy Fans</div></th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" valign="top">
        Looking for a fun game with unpredictable choices and consequences.
      </td>
      <td align="center" valign="top">
        Enjoying quick, replayable solo or pass-and-play sessions with friends.
      </td>
      <td align="center" valign="top">
        Exploring the board, managing items, and planning smart moves in battle.
      </td>
    </tr>
  </tbody>
</table>

<a id="travelers-dossier"></a>
<h2><img src="assets/img/icon_satchel.png" width="22" align="absmiddle" />&nbsp; III &middot; T H E &nbsp; T R A V E L E R ' S &nbsp; D O S S I E R</h2>
<p><sub><em>Playable Hero Archetypes &amp; Dual-Mode Skills</em></sub></p>

Each hero starts at **Tile 1** with a signature relic, a Minor Health Potion, and **two skills** (Board & Combat) on **independent cooldowns** that begin **READY on Turn 1**.

<table>
  <thead>
    <tr>
      <th align="center">Hero</th>
      <th align="left">Vitals &amp; Relic</th>
      <th align="left">Board &amp; Combat Skills</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" width="100">
        <img src="assets/img/char_cat_head.png" alt="Cat" width="48" /><br />
        <strong>Cat</strong><br />
        <sub><em>Nimble Prowler</em></sub>
      </td>
      <td>
        <strong>HP:</strong> 90 | <strong>ATK:</strong> 6 | <strong>DEF:</strong> 4 | <strong>EXP:</strong> +15%<br />
        <sub><strong>Relic:</strong> Cat's Agility Charm (+2 tiles)</sub>
      </td>
      <td>
        <strong>Lucky Paw</strong> <sub>(CD: 5)</sub> &mdash; Guarantees next roll is <strong>6</strong>.<br />
        <strong>Double Strike</strong> <sub>(CD: 4)</sub> &mdash; Strike twice in one combat turn.
      </td>
    </tr>
    <tr>
      <td align="center" width="100">
        <img src="assets/img/char_turtle_head.png" alt="Turtle" width="48" /><br />
        <strong>Turtle</strong><br />
        <sub><em>Iron Guardian</em></sub>
      </td>
      <td>
        <strong>HP:</strong> 120 | <strong>ATK:</strong> 4 | <strong>DEF:</strong> 7 | <strong>EXP:</strong> +5%<br />
        <sub><strong>Relic:</strong> Turtle Shell Buckler (+3 DEF)</sub>
      </td>
      <td>
        <strong>Slow &amp; Steady</strong> <sub>(CD: 5)</sub> &mdash; Cleanses curses; marches <strong>+4 tiles</strong> safely.<br />
        <strong>Iron Fortress</strong> <sub>(CD: 4)</sub> &mdash; Blocks all damage and ripostes.
      </td>
    </tr>
    <tr>
      <td align="center" width="100">
        <img src="assets/img/char_fox_head.png" alt="Fox" width="48" /><br />
        <strong>Fox</strong><br />
        <sub><em>Cunning Trickster</em></sub>
      </td>
      <td>
        <strong>HP:</strong> 95 | <strong>ATK:</strong> 7 | <strong>DEF:</strong> 3 | <strong>EXP:</strong> +20%<br />
        <sub><strong>Relic:</strong> Fox's Hunting Fang (+3 ATK)</sub>
      </td>
      <td>
        <strong>Serpent Whisperer</strong> <sub>(CD: 4)</sub> &mdash; +2 roll; charms snakes into a <strong>+3</strong> glide.<br />
        <strong>Vital Strike</strong> <sub>(CD: 3)</sub> &mdash; Guaranteed critical hit.
      </td>
    </tr>
    <tr>
      <td align="center" width="100">
        <img src="assets/img/char_raccoon_head.png" alt="Raccoon" width="48" /><br />
        <strong>Raccoon</strong><br />
        <sub><em>Crafty Scavenger</em></sub>
      </td>
      <td>
        <strong>HP:</strong> 100 | <strong>ATK:</strong> 5 | <strong>DEF:</strong> 4 | <strong>EXP:</strong> +10%<br />
        <sub><strong>Relic:</strong> Scavenger's First Aid Kit (+25 HP)</sub>
      </td>
      <td>
        <strong>Scrap Salvage</strong> <sub>(CD: 4)</sub> &mdash; Scavenges an item, or heals <strong>+15 HP</strong> if full.<br />
        <strong>Scavenge Strike</strong> <sub>(CD: 3)</sub> &mdash; Heals <strong>+10 HP</strong> on hit; loots rations on kill.
      </td>
    </tr>
  </tbody>
</table>

---

<a id="laws-of-fate"></a>
<h2><img src="assets/img/icon_dice_d6.png" width="22" align="absmiddle" />&nbsp; IV &middot; T H E &nbsp; L A W S &nbsp; O F &nbsp; F A T E</h2>
<p><sub><em>Main Gameplay Features</em></sub></p>

* **Tri-Act Mountain Trail:** 100 procedurally generated stones across **Act I: Emerald Forest** (1–30), **Act II: Deep Caverns** (31–70), and **Act III: Crimson Summit** (71–100), with escalating snake density, anti-clustering gaps, and safe milestone anchors (`1`, `30`, `70`, `100`).
* **Run Fate Modifiers & Landmarks:** Each run rolls 1 of 5 `BoardModifier` rules (*Balanced Ascent*, *Serpent's Eclipse*, *Merchant Caravan*, *Celestial Alignment*, *Shrouded Labyrinth*) alongside Fog of War and visible Landmarks (`SHRINE`, `MERCHANT`, `TREASURE`, `CROSSROADS`).
* **4-Slot Tactical Satchel:** Single-use potions, equipment, and dice utilities (`Loaded Golden Die`, `Heavy Lead Boots`, `Snake Charmer's Flute`), Equal-Value Merchant Barter, and Sanctuary curse cleansing.
* **D20 Combat & Serpent Mastery:** Battle 9 Act-tiered serpent species (*Venomous*, *Regenerating*, *Evasive*). Victories grant permanent `+1 ATK` and `+5 Max HP` plus Act trophies; fleeing or losing triggers an Acrobatics D20 coil tumble.
* **Dynamic Pursuer & Summit Boss:** **The Pale Shepherd** awakens after 4–7 dormant turns (scaled by party size) to stalk lagging players. **The Dawn Warden** guards Tile 100 in a two-phase trial (*Celestial Guardian* &rarr; *Solar Ascension*, where Defending extinguishes *Solar Burn*).
* **Solo & Pass & Play Epilogues:** Supports 1–4 local players with a Ken Burns storybook epilogue (`EndingStoryScreen`) and run analytics (`GameSummaryScreen`).

---

<a id="artificers-ledger"></a>
<h2><img src="assets/img/item_shield_iron.png" width="22" align="absmiddle" />&nbsp; V &middot; T H E &nbsp; A R T I F I C E R ' S &nbsp; L E D G E R</h2>
<p><sub><em>Technologies Used &amp; OOP Pillars Demonstrated</em></sub></p>

| Layer | Technology |
| :--- | :--- |
| **Language & Runtime** | Java 8+ (source/target compatibility `8`) |
| **Game Framework** | libGDX `1.14.2` (`gdx`, `gdx-freetype`, `gdx-video`) |
| **Desktop Backend** | LWJGL `3.4.3` (`gdx-backend-lwjgl3`) |
| **Build & Packaging** | Gradle Wrapper (`9.8.0`), Construo `2.2.2` |

<details>
<summary><strong>OOP Pillars Demonstrated</strong> &mdash; <em>Encapsulation, Abstraction, Inheritance &amp; Polymorphism with code</em></summary>
<br />

**1. Encapsulation** &mdash; `Entity` and `Inventory` protect internal state (`health`, `attack`, `defense`, 4-slot `items`) behind controlled mutators and validation:
```java
// core/.../items/Inventory.java
public boolean addItem(Item item) {
    if (isFull()) {
        return false;
    }
    items.add(item);
    return true;
}
```

**2. Abstraction** &mdash; `Tile` and `ClassSkill` define high-level contracts without exposing concrete tile or hero mechanics:
```java
// core/.../board/Tile.java
public abstract class Tile {
    public abstract void onLand(Player player);
}
```

**3. Inheritance** &mdash; Specialized tile and entity models extend shared base classes (`LadderTile extends Tile`, `SnakeTile extends Tile`, `Player extends Entity`, `Enemy extends Entity`):
```java
// core/.../board/LadderTile.java
public class LadderTile extends Tile {
    @Override
    public void onLand(Player player) {
        applyEffect(player);
    }
}
```

**4. Polymorphism (Strategy Pattern)** &mdash; `CharacterClass` instantiates a `ClassSkill` (`CatAgilitySkill`, `TurtleShellSkill`, `FoxCunningSkill`, `RaccoonScavengeSkill`), allowing screens to invoke `execute()` and `executeCombat()` uniformly:
```java
// core/.../skills/ClassSkill.java
public interface ClassSkill {
    SkillResult execute(Player player, RollOfFateGame game);
    default SkillResult executeCombat(Player player, Enemy enemy, BattleSystem battleSystem) {
        return new SkillResult(false, "No active combat skill.");
    }
}
```

</details>

<details>
<summary><strong>Project Structure</strong> &mdash; <em>Modules, packages, and asset layout</em></summary>

```text
Snakes-and-Ladders-Roll-of-Fate/
├── assets/
│   ├── audio/              # Act music tracks (MP3) and procedural SFX (OGG)
│   ├── img/                # Hero & serpent sprites, bosses, items, UI icons, team avatars
│   ├── screenshots/        # Verified gameplay and UI screenshots
│   ├── ui/                 # Fonts (Fredoka, Quicksand, Sniglet) and Scene2D skin
│   └── video/              # Main menu background video (MP4 / WebM)
├── core/                   # Shared libGDX game logic & verification suites
│   └── src/main/java/.../  # audio, board, entities, items, screens, skills, systems, ui
├── lwjgl3/                 # Desktop launcher (1280x720 window, F11 fullscreen) & Construo config
├── docs/
│   ├── devlogs/            # 39 sequential sprint devlogs (devlog-01 to devlog-39)
│   ├── CONTRIBUTING.md     # Branching strategy & commit guidelines
│   └── STRUCTURE.md        # Detailed class architecture & diagrams
├── scripts/                # Node.js procedural SFX synthesis scripts
├── CREDITS.md              # Asset, music, font, and AI-assisted art attributions
├── build.gradle            # Multi-project Gradle configuration (Java 8)
├── gradle.properties       # libGDX 1.14.2, LWJGL 3.4.3, version 1.0.0
└── settings.gradle         # Subprojects (:lwjgl3, :core)
```

</details>

---

<a id="setting-forth"></a>
<h2><img src="assets/img/item_swift_boots.png" width="22" align="absmiddle" />&nbsp; VI &middot; S E T T I N G &nbsp; F O R T H</h2>
<p><sub><em>Instructions for Running the Program, Verification Tests &amp; Keybindings</em></sub></p>

**Prerequisites:** JDK 8+ on `PATH` and Git.

```bash
git clone https://github.com/Slytherin-io/Snakes-and-Ladders-Roll-of-Fate.git
cd Snakes-and-Ladders-Roll-of-Fate
```

```powershell
# Launch Desktop Game (Windows)
.\gradlew lwjgl3:run

# Run Verification Suites (11 BugFix, 9 ClassSkill, 23 Inventory, 1,000-Run Board Sim)
.\gradlew :core:testBugFixes :core:testClassSkills :core:testInventory :core:testBoard
```

```bash
# Launch Desktop Game (macOS / Linux)
./gradlew lwjgl3:run
```

| Context | Action | Keys |
| :--- | :--- | :--- |
| **Global** | Fullscreen / 1280&times;720 Window | <kbd>F11</kbd> |
| **Board** | Roll Dice / Board Skill / Satchel / Pause | <kbd>Space</kbd> (<kbd>R</kbd>, <kbd>Enter</kbd>) &middot; <kbd>Q</kbd>/<kbd>E</kbd> &middot; <kbd>I</kbd>/<kbd>Tab</kbd> &middot; <kbd>P</kbd>/<kbd>Esc</kbd> |
| **Combat** | Attack / Defend / Skill / Item / Escape | <kbd>1</kbd> &middot; <kbd>2</kbd> &middot; <kbd>3</kbd> (<kbd>Q</kbd>) &middot; <kbd>4</kbd> (<kbd>I</kbd>) &middot; <kbd>5</kbd> |
| **Epilogue** | Next / Previous Slide | <kbd>Space</kbd>, <kbd>Enter</kbd>, <kbd>D</kbd>, <kbd>&rarr;</kbd> &middot; <kbd>A</kbd>, <kbd>&larr;</kbd> |

---

<a id="visual-chronicle"></a>
<h2><img src="assets/img/item_flute.png" width="22" align="absmiddle" />&nbsp; VII &middot; T H E &nbsp; V I S U A L &nbsp; C H R O N I C L E</h2>
<p><sub><em>Sample Screenshots</em></sub></p>

<table>
  <tr>
    <td width="50%" align="center">
      <img src="assets/screenshots/board_act1_snake.png" alt="Act I Emerald Forest" width="100%" /><br />
      <sub><strong>Act I: Emerald Forest</strong> &mdash; Fog of War, Fate banner &amp; HUD</sub>
    </td>
    <td width="50%" align="center">
      <img src="assets/screenshots/board_act3_snake.png" alt="Act III Crimson Summit" width="100%" /><br />
      <sub><strong>Act III: Crimson Summit</strong> &mdash; High-stakes serpent cliffs</sub>
    </td>
  </tr>
  <tr>
    <td width="50%" align="center">
      <img src="assets/screenshots/battle_act1_snake.png" alt="Combat Arena" width="100%" /><br />
      <sub><strong>D20 Combat Arena</strong> &mdash; Turn-based serpent duel</sub>
    </td>
    <td width="50%" align="center">
      <img src="assets/screenshots/barter_modal_crop.png" alt="Merchant Barter" width="100%" /><br />
      <sub><strong>Merchant Barter</strong> &mdash; Equal-tier exchange &amp; curse trades</sub>
    </td>
  </tr>
  <tr>
    <td width="50%" align="center">
      <img src="assets/screenshots/shepherd_board_dialogue_beat1.png" alt="The Pale Shepherd" width="100%" /><br />
      <sub><strong>The Pale Shepherd</strong> &mdash; Pursuer confrontation dialogue</sub>
    </td>
    <td width="50%" align="center">
      <img src="assets/screenshots/ending_slide_victory_summit.png" alt="Victory Epilogue" width="100%" /><br />
      <sub><strong>Summit Epilogue</strong> &mdash; Throne of Fate victory slide</sub>
    </td>
  </tr>
</table>

---

<a id="uncharted-horizons"></a>
<h2><img src="assets/img/item_feather.png" width="22" align="absmiddle" />&nbsp; VIII &middot; U N C H A R T E D &nbsp; H O R I Z O N S</h2>
<p><sub><em>Known Limitations &amp; Future Improvements</em></sub></p>

<table>
  <thead>
    <tr>
      <th align="center" width="50%">Known Limitations</th>
      <th align="center" width="50%">Future Improvements</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td valign="top">
        &bull; <strong>Desktop &amp; local only:</strong> Runs on desktop computers (Windows, macOS, Linux) with solo or same-device pass-and-play&mdash;no online multiplayer or mobile version yet.<br />
        &bull; <strong>Preset heroes:</strong> Players choose from 4 fixed characters rather than creating custom ones.<br />
        &bull; <strong>Single-session runs:</strong> No save/load feature or cloud progress; each game is played in one sitting.<br />
        &bull; <strong>Focused scope:</strong> Turn-based battles only, with a set pool of enemies, items, and story endings.
      </td>
      <td valign="top">
        &bull; Save and load system to continue a journey later.<br />
        &bull; Online multiplayer so friends can play across different devices.<br />
        &bull; More playable heroes, random events, and mobile/web support.<br />
        &bull; Automated unit tests and an official project license.
      </td>
    </tr>
  </tbody>
</table>

---

<a id="fellowship-scribes"></a>
<h2><img src="assets/img/icon_multi.png" width="22" align="absmiddle" />&nbsp; IX &middot; T H E &nbsp; F E L L O W S H I P &nbsp; &amp; &nbsp; S C R I B E S</h2>
<p><sub><em>Team Members, Roles &amp; Project Contributors</em></sub></p>

<p><strong>Team Slytherin</strong></p>

<table>
  <thead>
    <tr>
      <th align="center">Avatar</th>
      <th align="left">Member</th>
      <th align="left">Role</th>
      <th align="left">GitHub</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center" width="96">
        <img src="assets/img/dev/profile_domanico.jpg" alt="Dorothy Anne R. Domanico" width="72" />
      </td>
      <td><strong>Dorothy Anne R. Domanico</strong></td>
      <td>Lead Designer &amp; Asset Developer</td>
      <td><a href="https://github.com/chrysolace">@chrysolace</a></td>
    </tr>
    <tr>
      <td align="center" width="96">
        <img src="assets/img/dev/profile_samson.jpg" alt="John Calvin D. Samson" width="72" />
      </td>
      <td><strong>John Calvin D. Samson</strong></td>
      <td>Project Leader &amp; Documentation Head</td>
      <td><a href="https://github.com/notvyn">@notvyn</a></td>
    </tr>
    <tr>
      <td align="center" width="96">
        <img src="assets/img/dev/profile_seda.jpg" alt="John Emmanuel Q. Seda" width="72" />
      </td>
      <td><strong>John Emmanuel Q. Seda</strong></td>
      <td>Lead Systems Developer &amp; Programmer</td>
      <td>
        <a href="https://github.com/TinolaSaMoguMogu">@TinolaSaMoguMogu</a><br />
      </td>
    </tr>
  </tbody>
</table>

<div align="center">
  <table>
    <tr>
      <td align="center" width="680">
        <img src="assets/img/icon_heart.png" alt="Gratitude" width="24" /><br />
        <strong>SPECIAL ACKNOWLEDGMENT</strong><br />
        <sub><em>OOP 101 Instructor &amp; Mentor &middot; Batangas State University (CS 2103)</em></sub>
        <p>
          Heartfelt thanks to <strong>Ms. Fatima Marie P. Agdon, MSCS</strong> (Ma'am Fatima) for her guidance, feedback, and support throughout the journey of building <em>Snakes and Ladders: Roll of Fate</em>.
        </p>
        <a href="https://github.com/morepancakestacks/">
          <img src="https://img.shields.io/badge/GitHub-@morepancakestacks-2E5A36?style=for-the-badge&logo=github&logoColor=F5ECD7&labelColor=1A1D1A" alt="Ma'am Fatima on GitHub" />
        </a>
      </td>
    </tr>
  </table>
</div>

<details>
<summary><strong>AI Usage Disclosure</strong> &mdash; <em>Transparency on AI-assisted tools and assets</em></summary>
<br />

* **Visual Assets:** Board parallax backgrounds, ending epilogue slides, and *The Dawn Warden* boss sprite were AI-generated and refined by the team; the main title logo was refined by AI. Playable hero sprites (`Cat`, `Turtle`, `Fox`, `Raccoon`) and serpent enemies were hand-drawn by **Dorothy Anne R. Domanico**.
* **Development &amp; Documentation:** AI coding assistants were used to help draft boilerplate, troubleshoot bugs, and polish documentation (`README.md`, `CREDITS.md`, and devlogs). All OOP architecture, gameplay logic, and final code were reviewed, tested, and verified by **Team Slytherin**.

</details>

See [`CREDITS.md`](CREDITS.md) for asset attributions, and [`docs/STRUCTURE.md`](docs/STRUCTURE.md), [`docs/CONTRIBUTING.md`](docs/CONTRIBUTING.md), and [`docs/devlogs/`](docs/devlogs/) for architectural notes and sprint history.

<hr />

<div align="center">
  <img src="assets/img/menu_title.png" alt="Snakes and Ladders: Roll of Fate" width="240" />
  <p>
    Made with <img src="assets/img/icon_dice_d6.png" alt="D6" width="18" align="absmiddle" /> and <img src="assets/img/icon_heart.png" alt="Heart" width="18" align="absmiddle" /> by <strong>Team Slytherin</strong> &middot; BatStateU &middot; CS-2103 &middot; 2026
  </p>
  <p><sub><em>May the ladders rise to meet your stride, and may the Dawn Warden yield at the hundredth stone.</em></sub></p>
</div>
