/*
 * Raymond Tan
 * 2026-12-18
 * Driver Class
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

public class BroSmash extends Game {
	// ------------------- Screen Transfer Logic -------------------

	// constants for logic
	public static final int GRAVITY = 3; // acceleration of gravity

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

	/**
	 * Adds main menu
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
	 * removes main menu
	 */
	public void removeMainMenu() {
		mainMenu.setVisible(false);
		remove(mainMenu);
		revalidate();
		repaint(); // force java to repaint it
	}
	public void removeWeaponSelect() {
		weaponSelect.setVisible(false);
		remove(weaponSelect);
		revalidate();
		repaint();
	}
	/**
	 * removes main menu and creates actual fighting game
	 */
	public void startGame() {
		removeMainMenu();
		addWeaponSelect();
	}


	/**
	 * starts up the game
	 */
	public static void main(String[] args) {
		BroSmash game = new BroSmash();
		game.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		game.setVisible(true);
		game.initComponents();
		game.setBackground(Color.BLACK);
	}

	/**
	 * runs when game is created
	 */
	@Override
	public void setup() {
		setDelay(DELAY_TIME); // setting delay time
		setFocusable(true); // allows the window to get key presses
		addMainMenu();
	}

	/**
	 * runs every tick of delay
	 */
	@Override
	public void act() {
		// TODO Auto-generated method stub

	}

	// ------------------- Game Logic -------------------

	/**
	 * sets all game objects needed to play
	 */
	public void createGame() {
		Player p1 = new Player(this, 100, 100);
		add(p1);
	}
}
