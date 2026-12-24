/*
- Raymond Tan
- 2026-12-18
- Driver Class
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

public class BroSmash extends Game {
	// ------------------- Screen Transfer Logic -------------------

	// constants for logic
	public static final double GRAVITY = 1.5; // acceleration of gravity

	// constants for game loop
	private static final int DELAY_TIME = 20; // delay in ms
	private static final int TICKS_PER_SECOND = 1000 / DELAY_TIME;

	// constants for the window, the game fills the whole screen
	private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
	private static final int WINDOW_WIDTH = (int) SCREEN_SIZE.getWidth(); // width of the window in pixels
	private static final int WINDOW_HEIGHT = (int) SCREEN_SIZE.getHeight(); // height of the window in pixels

	// fields for the main menu
	private MainMenu mainMenu;
	private WeaponSelect weaponSelect;

	private boolean gameRunning;

	// players
	Player p1;
	Player p2;

	// platform
	Platform platform;

	/**
	 * - - Adds main menu
	 */
	public void addMainMenu() {
		mainMenu = new MainMenu(this);
		add(mainMenu);
	}

	public void addWeaponSelect() {
		weaponSelect = new WeaponSelect(this);
		add(weaponSelect);
	}

	/**
	 * - - removes main menu
	 */
	public void removeMainMenu() {
		mainMenu.setVisible(false);
		remove(mainMenu);
		revalidate();
		repaint();
	}

	/**
	 * - - removes weapon select
	 */
	public void removeWeaponSelect() {
		weaponSelect.setVisible(false);
		remove(weaponSelect);
		revalidate();
		repaint();
	}

	/**
	 * - - removes main menu and creates weapon select
	 */
	public void startWeaponSelect() {
		removeMainMenu();
		addWeaponSelect();
	}

	/**
	 * - removes weapon select and creates fighting screen
	 */
	public void startGame() {
		removeWeaponSelect();
		createGame();
		super.startGame();
	}

	/**
	 * - starts up the game
	 */
	public static void main(String[] args) {
		BroSmash game = new BroSmash();
		game.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		game.setVisible(true);
		game.initComponents();
		game.setBackground(Color.BLACK);
	}

	/**
	 * - - runs when game is created
	 */
	@Override
	public void setup() {
		setDelay(DELAY_TIME); // setting delay time
		setFocusable(true); // allows the window to get key presses
		addMainMenu();
	}

	// ------------------- Game Logic -------------------

	/**
	 * - sets all game objects needed to play
	 */
	public void createGame() {
		// set up main platform
		platform = new Platform(getFieldWidth() / 4, (int) (getFieldHeight() * 0.7), getFieldWidth() / 2, 25);
		add(platform);

		int platRight = platform.getX() + platform.getWidth();
		int p2SpawnX = platRight - (int) (getHeight() * .15 * .65);
		int p2SpawnY = platform.getY() - 100;

		p1 = new Player(this, getFieldWidth() / 2, 100, platform, Color.RED);
		p2 = new Player(this, p2SpawnX, p2SpawnY, platform, Color.CYAN);

		add(p2);
		add(p1);
		gameRunning = true;
	}

	/**
	 * - checks and moves player one
	 */
	public void p1Movement() {

		// movement set if airborne
		if (p1.getAirborne()) {
			p1.airborneDeleceration();
			if (WKeyPressed()) {
				p1.dashUp();
			} else if (SKeyPressed()) {
				p1.dashDown();
			} else if (DKeyPressed()) {
				p1.dashRight();
			} else if (AKeyPressed()) {
				p1.dashLeft();
			}
		}
		// movement set if grounded
		else {
			if (WKeyPressed()) {
				p1.dashUp();
			} else if (SKeyPressed()) {
				// dodge or smth?
			} else if (DKeyPressed()) {
				p1.runRight();
			} else if (AKeyPressed()) {
				p1.runLeft();
			}
			// no key pressed
			else {
				p1.standStill();
			}

		}

		p1.movePlayer();
		// check if player is on a platform
		if (p1.checkPlatform(platform)) {
			p1.runPlatformLogic(platform);
		}

	}
	
	/**
	 * - checks and moves player two
	 */
	public void p2Movement() {

		// movement set if airborne
		if (p2.getAirborne()) {
			p2.airborneDeleceration();
			if (upKeyPressed()) {
				p2.dashUp();
			} else if (downKeyPressed()) {
				p2.dashDown();
			} else if (rightKeyPressed()) {
				p2.dashRight();
			} else if (leftKeyPressed()) {
				p2.dashLeft();
			}
		}
		// movement set if grounded
		else {
			if (upKeyPressed()) {
				p2.dashUp();
			} else if (downKeyPressed()) {
				// dodge or smth?
			} else if (rightKeyPressed()) {
				p2.runRight();
			} else if (leftKeyPressed()) {
				p2.runLeft();
			}
			// no key pressed
			else {
				p2.standStill();
			}

		}

		p2.movePlayer();
		// check if player is on a platform
		if (p2.checkPlatform(platform)) {
			p2.runPlatformLogic(platform);
		}

	}

	/**
	 * - runs every tick of delay
	 */
	@Override
	public void act() {
		// don't run act if game hasn't started yet
		if (!gameRunning) {
			return;
		}
		p1Movement();
		p2Movement();

	}
}