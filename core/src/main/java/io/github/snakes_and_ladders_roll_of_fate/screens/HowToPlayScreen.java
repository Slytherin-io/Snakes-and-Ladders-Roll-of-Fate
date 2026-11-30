package io.github.snakes_and_ladders_roll_of_fate.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import io.github.snakes_and_ladders_roll_of_fate.RollOfFateGame;
import io.github.snakes_and_ladders_roll_of_fate.audio.AudioManager;
import io.github.snakes_and_ladders_roll_of_fate.ui.UIUtils;

/**
 * How To Play — a single scrollable, eight-step walkthrough of the climb.
 * Boss names and mechanics are deliberately withheld; only whispers and
 * legends hint at what waits on the middle trail and at the summit.
 * Scroll: mouse wheel / UP-DOWN / PAGE UP-DOWN / HOME-END.  ESC returns to menu.
 */
public class HowToPlayScreen implements Screen {

    private final RollOfFateGame game;
    private final Screen previousScreen;
    private Stage stage;
    private ScrollPane scrollPane;
    private Table contentTable;

    private static final float CONTENT_WIDTH = 1400f;

    // Fonts
    private BitmapFont badgeFont, subFont, stepNumFont, stepTitleFont,
        bodyFont, whisperFont, navFont, hintFont;

    // Palette
    private final Color leather   = Color.valueOf("#c89259");
    private final Color pillBrown = Color.valueOf("#854b25");
    private final Color gold      = Color.valueOf("#ffd54f");
    private final Color cream     = Color.valueOf("#fffdfa");
    private final Color darkInk   = Color.valueOf("#361704");
    private final Color shepherd  = Color.valueOf("#b39ddb"); // pale violet whisper
    private final Color warden    = Color.valueOf("#ffb74d"); // amber legend

    public HowToPlayScreen(RollOfFateGame game) {
        this(game, null);
    }

    public HowToPlayScreen(RollOfFateGame game, Screen previousScreen) {
        this.game = game;
        this.previousScreen = previousScreen;
    }

    @Override
    public void show() {
        stage = new Stage(new ExtendViewport(1920, 1080));
        Gdx.input.setInputProcessor(stage);

        badgeFont     = UIUtils.createFont("ui/Fredoka-Bold.ttf", 32, Color.WHITE);
        subFont       = UIUtils.createFont("ui/Fredoka-SemiBold.ttf", 22, Color.valueOf("#e8d5b5"));
        stepNumFont   = UIUtils.createFont("ui/Fredoka-Bold.ttf", 34, darkInk);
        stepTitleFont = UIUtils.createFont("ui/Fredoka-Bold.ttf", 28, gold);
        bodyFont      = UIUtils.createFont("ui/Fredoka-SemiBold.ttf", 25, cream);
        whisperFont   = UIUtils.createFont("ui/Fredoka-SemiBold.ttf", 22, cream);
        navFont       = UIUtils.createFont("ui/Fredoka-Bold.ttf", 24, Color.WHITE);
        hintFont      = UIUtils.createFont("ui/Fredoka-SemiBold.ttf", 18, Color.valueOf("#c9a876"));

        buildLayout();
        buildGuide();
        scrollPane.layout();
        scrollPane.setScrollY(0);
        stage.setScrollFocus(scrollPane);
    }

    // =====================================================================
    //  SHELL
    // =====================================================================
    private void buildLayout() {
        Table root = new Table();
        root.setFillParent(true);
        root.center();

        // Badge
        Label badge = new Label("HOW TO PLAY", new Label.LabelStyle(badgeFont, Color.WHITE));
        Table badgeBox = new Table();
        badgeBox.setBackground(UIUtils.createRoundedDrawable(400, 64, 20, pillBrown));
        badgeBox.add(badge).pad(8, 44, 8, 44);
        root.add(badgeBox).size(400, 64).padBottom(8).center().row();

        // Subtitle
        Label sub = new Label("The whole climb, in eight short steps.", new Label.LabelStyle(subFont, Color.valueOf("#e8d5b5")));
        sub.setAlignment(Align.center);
        root.add(sub).padBottom(12).center().row();

        // Scroll panel
        Table panel = new Table();
        panel.setBackground(UIUtils.createRoundedDrawable(1520, 780, 22,
            Color.valueOf("#261105fa"), leather, 4));
        panel.pad(20, 26, 20, 26);

        contentTable = new Table();
        contentTable.top().left();

        ScrollPane.ScrollPaneStyle spStyle = new ScrollPane.ScrollPaneStyle();
        spStyle.vScroll     = UIUtils.createRoundedDrawable(16, 60, 8, Color.valueOf("#120701"));
        spStyle.vScrollKnob = UIUtils.createRoundedDrawable(16, 90, 8, leather, pillBrown, 2);

        scrollPane = new ScrollPane(contentTable, spStyle);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setOverscroll(false, false);
        scrollPane.setSmoothScrolling(true);
        scrollPane.setScrollbarsVisible(true);

        panel.add(scrollPane).expand().fill();
        root.add(panel).size(1520, 780).padBottom(6).center().row();

        // Scroll hint
        String escHint = (previousScreen != null) ? "ESC: RESUME" : "ESC: BACK TO MENU";
        Label hint = new Label("SCROLL: MOUSE WHEEL or UP / DOWN   |   " + escHint,
            new Label.LabelStyle(hintFont, Color.valueOf("#c9a876")));
        hint.setAlignment(Align.center);
        root.add(hint).padBottom(8).center().row();

        // Back button
        TextButton.TextButtonStyle backStyle = new TextButton.TextButtonStyle();
        backStyle.up = UIUtils.createRoundedDrawable(280, 56, 16, pillBrown);
        backStyle.over = UIUtils.createRoundedDrawable(280, 56, 16, Color.valueOf("#9c572b"));
        backStyle.font = navFont;
        backStyle.fontColor = Color.WHITE;
        String backText = (previousScreen != null) ? "RESUME" : "BACK TO MENU";
        TextButton backBtn = new TextButton(backText, backStyle);
        UIUtils.addScaleHoverEffect(backBtn);
        backBtn.addListener(new ChangeListener() {
            @Override public void changed(ChangeEvent e, Actor a) { returnToMenu(); }
        });
        root.add(backBtn).size(280, 56).center().row();

        stage.addActor(root);
    }

    private void returnToMenu() {
        if (game.getAudioManager() != null) game.getAudioManager().playSound(AudioManager.SoundEffect.CLICK);
        if (previousScreen != null) {
            game.setScreen(previousScreen);
        } else {
            game.setScreen(new MainMenuScreen(game));
        }
    }

    // Guide card layout helpers
    private Table stepCard(int number, String title) {
        Table card = new Table();
        card.top().left();
        card.setBackground(UIUtils.createRoundedDrawable(1400, 200, 16,
            Color.valueOf("#150802f0"), pillBrown, 2));
        card.pad(18, 24, 18, 24);

        Table header = new Table();
        Label num = new Label(String.valueOf(number), new Label.LabelStyle(stepNumFont, darkInk));
        num.setAlignment(Align.center);
        Table numBadge = new Table();
        numBadge.setBackground(UIUtils.createRoundedDrawable(64, 64, 16, gold, leather, 2));
        numBadge.add(num).size(64, 64).center();
        header.add(numBadge).size(64, 64).padRight(18);

        Label titleLabel = new Label(title, new Label.LabelStyle(stepTitleFont, gold));
        titleLabel.setAlignment(Align.left);
        header.add(titleLabel).expandX().left();
        card.add(header).width(1352).left().padBottom(10).row();
        return card;
    }

    private Table keyCard(String title) {
        Table card = new Table();
        card.top().left();
        card.setBackground(UIUtils.createRoundedDrawable(1400, 120, 16,
            Color.valueOf("#150802f0"), leather, 2));
        card.pad(16, 24, 16, 24);
        Label titleLabel = new Label(title, new Label.LabelStyle(stepTitleFont, gold));
        card.add(titleLabel).left().padBottom(8).row();
        return card;
    }

    private void line(Table card, String text) {
        Label l = new Label("-  " + text, new Label.LabelStyle(bodyFont, cream));
        l.setWrap(true);
        card.add(l).width(1340).left().padBottom(6).row();
    }

    private void whisper(Table card, String text, Color color) {
        Label l = new Label(text, new Label.LabelStyle(whisperFont, color));
        l.setWrap(true);
        card.add(l).width(1340).left().padTop(6).padBottom(2).row();
    }

    private void addCard(Table card) {
        contentTable.add(card).width(CONTENT_WIDTH).padBottom(18).row();
    }

    // =====================================================================
    //  THE EIGHT STEPS
    // =====================================================================
    private void buildGuide() {
        contentTable.clear();

        // Hero archetypes and dual skill loadouts
        Table s1 = stepCard(1, "PICK YOUR HERO");
        line(s1, "Four heroes, one per player: Cat, Turtle, Fox, Raccoon.");
        line(s1, "Every hero has 2 distinct abilities: an exploration skill on the board (Q or E) and a combat skill in battle (5). Both start READY (0 turn cooldown) on Turn 1!");
        line(s1, "Cat: Leap 2 tiles ahead on the board; strike twice in combat (Board CD: 5, Combat CD: 4).");
        line(s1, "Turtle: +3 DEF ward on the board; Iron Fortress blocks all damage and ripostes in combat (Board CD: 5, Combat CD: 4).");
        line(s1, "Fox: +2 sprint on the board; guaranteed critical Vital Strike in combat (Board CD: 4, Combat CD: 3).");
        line(s1, "Raccoon: Scavenge free supplies on the board; Scavenge Strike heals +10 HP on hit plus rations on kill in combat (Board CD: 4, Combat CD: 3).");
        line(s1, "Fragile heroes earn bonus EXP faster; tanks simply survive longer.");
        addCard(s1);

        // Movement mechanics and 3-Act progression
        Table s2 = stepCard(2, "ROLL AND CLIMB");
        line(s2, "Press SPACE or R to roll the D6 and advance tile by tile. The climb is 100 tiles.");
        line(s2, "Act 1: Emerald Forest (Tiles 1-30) | Act 2: Deep Caverns (Tiles 31-70) | Act 3: Crimson Summit (Tiles 71-100).");
        line(s2, "Tile landmarks reveal shrines, crossroads, and hidden caches along the trail.");
        whisper(s2, "Legend: the summit is not an empty throne. Something old waits at the top of the last tile.", warden);
        addCard(s2);

        // Board tiles, ladders, and serpent encounters
        Table s3 = stepCard(3, "READ THE TILES");
        line(s3, "Plain stone: safe ground. Grants EXP and reveals trail narratives.");
        line(s3, "LADDER: climb higher. Apex rungs may tempt you with risky shortcuts!");
        line(s3, "SNAKE: a serpent ambush. Win to hold your ground, gain permanent stats, and claim Act-exclusive spoils.");
        line(s3, "Lose or flee, and you slide down the coils unless warded by a shield or cunning lore.");
        addCard(s3);

        // Tactical turn-based combat system
        Table s4 = stepCard(4, "FIGHT SMART");
        line(s4, "ATTACK (1): roll the D20. 20 is a crit, 1 is a miss, in between adds a small bonus.");
        line(s4, "DEFEND (2): halves incoming damage and extinguishes burning status effects!");
        line(s4, "ITEM (3): use a combat consumable or relic. ESCAPE (4): a D20 of 10+ slips away.");
        line(s4, "SKILL (5): unleash your class combat power.");
        whisper(s4, "Whisper: not every foe lets you run immediately. Stand your ground through the opening turns before a path opens.", shepherd);
        addCard(s4);

        // Serpent archetypes and combat behaviors
        Table s5 = stepCard(5, "KNOW YOUR SERPENTS");
        line(s5, "Venomous Viper: high attack, low health. Its bite poisons you for 3 turns.");
        line(s5, "Armored Python: tough and slow, regenerating health every turn.");
        line(s5, "Shadow Asp: dodges 1 in 5 attacks and crits on rolls of 18+.");
        line(s5, "Deeper tiles breed stronger serpents. Bring potions and relics.");
        addCard(s5);

        // Inventory capacity, single-use relics, and satchel management
        Table s6 = stepCard(6, "MIND YOUR SATCHEL");
        line(s6, "Four slots. On the board, use one item per turn before rolling (I or TAB) or drop unneeded gear.");
        line(s6, "All relics and equipment are powerful single-use items (durability 1) providing tactical buffs and hazard shields.");
        line(s6, "Cursed burdens cannot be dropped manually; cleanse them at Ancient Shrines.");
        line(s6, "Full satchel on victory? Swap an existing item or decline the drop without penalty.");
        addCard(s6);

        // Procedural story events, dilemmas, and shrine purifications
        Table s7 = stepCard(7, "WALK THE TRAIL'S CHOICES");
        line(s7, "Events offer choices; many roll a D20 against a hidden difficulty.");
        line(s7, "Some options need HP, EXP, a shield (DEFENSE/WARD item), or an item to barter.");
        line(s7, "Shrines offer healing, power rites, and sacred font purification for cursed wanderers.");
        line(s7, "Consequences are revealed only after you choose. Choose boldly.");
        whisper(s7, "Whisper: travelers speak of a quiet watcher on the middle trail. He does not hunt - he waits for the weary. Keep your strength up.", shepherd);
        addCard(s7);

        // Climactic summit trial and multi-phase ascension
        Table s8 = stepCard(8, "CLAIM THE SUMMIT");
        line(s8, "Tile 100 ends the board - and begins the final trial against the eternal guardian.");
        line(s8, "The guardian fights in two phases: celestial judgment followed by solar fury.");
        whisper(s8, "Legend: defend against the blinding solar burn to outlast the storm and earn glorious rebirth into the living world.", warden);
        addCard(s8);

        // QUICK KEYS
        Table keys = keyCard("QUICK KEYS");
        line(keys, "SPACE / R: Roll dice   |   Q / E: Board Skill   |   I / TAB: Satchel   |   P / ESC: Pause");
        line(keys, "1-5: Battle actions (Attack, Defend, Item, Escape, Skill)   |   ENTER / SPACE: Continue");
        line(keys, "Arrow keys / WASD: Menu navigation   |   Mouse wheel: Scroll this guide");
        addCard(keys);

        contentTable.invalidateHierarchy();
    }

    // =====================================================================
    //  LOOP & LIFECYCLE
    // =====================================================================
    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.09f, 0.05f, 0.03f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float speed = 620f;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            scrollPane.setScrollY(MathUtils.clamp(scrollPane.getScrollY() + speed * delta, 0, scrollPane.getMaxY()));
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            scrollPane.setScrollY(MathUtils.clamp(scrollPane.getScrollY() - speed * delta, 0, scrollPane.getMaxY()));
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.PAGE_DOWN)) {
            scrollPane.setScrollY(MathUtils.clamp(scrollPane.getScrollY() + scrollPane.getHeight(), 0, scrollPane.getMaxY()));
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.PAGE_UP)) {
            scrollPane.setScrollY(MathUtils.clamp(scrollPane.getScrollY() - scrollPane.getHeight(), 0, scrollPane.getMaxY()));
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.HOME)) scrollPane.setScrollY(0);
        if (Gdx.input.isKeyJustPressed(Input.Keys.END))  scrollPane.setScrollY(scrollPane.getMaxY());

        stage.act(delta);
        stage.draw();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) returnToMenu();
    }

    @Override
    public void resize(int width, int height) {
        if (width <= 0 || height <= 0) return;
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        if (stage != null) stage.dispose();
        if (badgeFont != null) badgeFont.dispose();
        if (subFont != null) subFont.dispose();
        if (stepNumFont != null) stepNumFont.dispose();
        if (stepTitleFont != null) stepTitleFont.dispose();
        if (bodyFont != null) bodyFont.dispose();
        if (whisperFont != null) whisperFont.dispose();
        if (navFont != null) navFont.dispose();
        if (hintFont != null) hintFont.dispose();
    }
}
