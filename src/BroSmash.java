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

	// constants for game loop
	private static final int DELAY_TIME = 40; // delay in ms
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

	/**
- Adds main menu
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
- removes main menu
	 */
	public void removeMainMenu() {
		mainMenu.setVisible(false);
		remove(mainMenu);
		revalidate();
		repaint();
	}

	/**
- removes weapon select
	 */
	public void removeWeaponSelect() {
		weaponSelect.setVisible(false);
		remove(weaponSelect);
		revalidate();
		repaint();
	}

	/**
- removes main menu and creates weapon select
	 */
	public void startWeaponSelect() {
		removeMainMenu();
		addWeaponSelect();
	}

	/**
- removes weapon select and creates fighting screen
	 */
	public void startGame() {
		removeWeaponSelect();
		createGame();
		super.startGame();
	}

<<<<<<< HEAD
	/**,.
- starts up the game
=======
	/**
	 * ,. starts up the game
>>>>>>> branch 'main' of https://github.com/raymond0tan-source/BroSmash
	 */
	public static void main(String[] args) {
		BroSmash game = new BroSmash();
		game.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		game.setVisible(true);
		game.initComponents();
		game.setBackground(Color.BLACK);
	}

	/**
- runs when game is created
	 */
	@Override
	public void setup() {
		setDelay(DELAY_TIME); // setting delay time
		setFocusable(true); // allows the window to get key presses
		addMainMenu();
	}

	// ------------------- Game Logic -------------------

	/**
- sets all game objects needed to play
	 */
<<<<<<< HEAD
	public void createGame() { 
		//set up main platform
		int fieldW = getFieldWidth();
		int fieldH = getFieldHeight();
		Platform platform = new Platform(fieldW / 4, (int) (fieldH * 0.7), fieldW / 2, 25);
		add(platform);

		Player p1 = new Player(this, fieldW / 2, 100, platform);
=======
	public void createGame() {
		p1 = new Player(this, 100, 100);
		p2 = new Player(this, getHeight() - 100, getWidth() - 100);

		add(p2);
>>>>>>> branch 'main' of https://github.com/raymond0tan-source/BroSmash
		add(p1);
		gameRunning = true;
	}

	/**
	 * checks and moves player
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
			
		} else {
			
		}

	}

	/**
- runs every tick of delay
	 */
	@Override
	public void act() {
		//don't run act if game hasn't started yeet
		if(!gameRunning) {
			return;
		}
		p1Movement();
		

	}
}