/*
- Raymond Tan & Jimmy Makedon
- 2026-12-18
- Driver Class
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.ArrayList;

import javax.swing.JLabel;

public class BroSmash extends Game {
	// ------------------- Screen Transfer Logic -------------------

	public static final int STARTING_LIVES = 5;

	// constants for game loop
	public static final int DELAY_TIME = 20; // delay in ms
	public static final int TICKS_PER_SECOND = 1000 / DELAY_TIME;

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

	// bare-bones percent displays
	private JLabel p1PercentLabel;
	private JLabel p2PercentLabel;

	private JLabel p1LivesLabel;
	private JLabel p2LivesLabel;

	// platform
	Platform platform;

	// stores all attacks
	ArrayList<Attack> attacks = new ArrayList<>();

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
	 * - removes main menu
	 */
	public void removeMainMenu() {
		if (mainMenu != null) {
			mainMenu.setVisible(false);
			remove(mainMenu);
			mainMenu = null;
			revalidate();
			repaint();
		}
	}

	/**
	 * - removes weapon select
	 */
	public void removeWeaponSelect() {
		if (weaponSelect != null) {
			weaponSelect.setVisible(false);
			remove(weaponSelect);
			weaponSelect = null;
			revalidate();
			repaint();
		}
	}

	/**
	 * - removes main menu and creates weapon select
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
	 * - runs when game is created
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
	private void createGame() {
		// set up main platform
		platform = new Platform(getFieldWidth() / 4, (int) (getFieldHeight() * 0.7), getFieldWidth() / 2, 25);
		add(platform);

		int p1SpawnX = platform.getX() + (int) (getFieldHeight() * .065);
		int p2SpawnX = platform.getRightX() - (int) (getFieldHeight() * .065);
		int SpawnY = platform.getY() - 200;

		p1 = new Player(this, p1SpawnX, SpawnY, platform, Color.RED); // create players
		p2 = new Player(this, p2SpawnX, SpawnY, platform, Color.CYAN);

		add(p2);
		add(p1);
		
		int labelLength = 150;
		int labelWidth = 30;
		int incrementX = 50;
		int incrementY = 20;
		
		p1PercentLabel = new JLabel("(P1) Damage Percent: 0%");
		p1PercentLabel.setForeground(Color.WHITE);
		p1PercentLabel.setBounds(incrementX, incrementY, labelLength, labelWidth);
		add(p1PercentLabel);

		p2PercentLabel = new JLabel("(P2) Damage Percent: 0%");
		p2PercentLabel.setForeground(Color.WHITE);
		p2PercentLabel.setBounds(getFieldWidth() - labelLength - incrementX, incrementY, labelLength, labelWidth);
		add(p2PercentLabel);

		p1LivesLabel = new JLabel("(P1) Lives:" + STARTING_LIVES);
		p1LivesLabel.setForeground(Color.WHITE);
		p1LivesLabel.setBounds(incrementX, incrementY * 2, labelLength, labelWidth);
		add(p1LivesLabel);

		p2LivesLabel = new JLabel("(P1) Lives:" + STARTING_LIVES);
		p2LivesLabel.setForeground(Color.WHITE);
		p2LivesLabel.setBounds(getFieldWidth() - labelLength - incrementX, incrementY * 2, labelLength, labelWidth);
		add(p2LivesLabel);

		gameRunning = true;
	}

	private void updateLabels() {
		int p1Display = (int) (p1.getDamagePercent() * 100);
		int p2Display = (int) (p2.getDamagePercent() * 100);

		p1PercentLabel.setText("(P1) Damage Percent: " + p1Display + "%");
		p2PercentLabel.setText("(P2) Damage Percent: " + p2Display + "%");
		
		p1LivesLabel.setText("(P1) Lives:" + p1.getLives());
		p2LivesLabel.setText("(P2) Lives:" + p2.getLives());
	}

	/**
	 * - checks and moves player one
	 */
	private void p1Movement() {
		p1.reduceDashCooldown();
		p1.reduceHitstun();
		if (!p1.isInHitstun()) {
			// movement set if airborne
			if (p1.getAirborne()) {
				p1.airborneDeleceration();
				if (EKeyPressed() && p1.getCurDashCooldown() <= 0 && p1.getDashesRemaining() > 0) {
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
				// still allow player to move if cannot dash
				else {
					if (DKeyPressed()) {
						p1.airborneRunRight();
					} else if (AKeyPressed()) {
						p1.airborneRunLeft();
					} else if (SKeyPressed()) {
						p1.airborneRunDown();
					}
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
		}

		// logic when touching platform
		if (platform.isTouchingPlayer(p1)) {
			p1.resetDashesRemaining();
			handlePlayerCollisionIfNeeded(p1);
		}
		p1.movePlayer();
	}

	private void handlePlayerCollisionIfNeeded(Player p) {
		platform.handlePlayerCollision(p);
	}

	private void p1Attack() {
		if (XKeyPressed()) {
			p1.attackOne();
		} else if (CKeyPressed()) {
			p1.attackTwo();
		} else if (VKeyPressed()) {
			p1.attackThree();
		}
	}

	private void p2Attack() {
		if (IKeyPressed()) {
			p2.attackOne();
		} else if (OKeyPressed()) {
			p2.attackTwo();
		} else if (PKeyPressed()) {
			p2.attackThree();
		}
	}

	/**
	 * - checks and moves player two
	 */
	private void p2Movement() {
		p2.reduceDashCooldown();
		p2.reduceHitstun();
		if (!p2.isInHitstun()) {
			// movement set if airborne
			if (p2.getAirborne()) {
				p2.airborneDeleceration();
				if (rightControlKeyPressed() && p2.getCurDashCooldown() <= 0 && p2.getDashesRemaining() > 0) {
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
				// still allow player to move if cannot dash
				else {
					if (rightKeyPressed()) {
						p2.airborneRunRight();
					} else if (leftKeyPressed()) {
						p2.airborneRunLeft();
					} else if (downKeyPressed()) {
						p2.airborneRunDown();
					}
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
		}

		// logic when touching platform
		if (platform.isTouchingPlayer(p2)) {
			p2.resetDashesRemaining();
			handlePlayerCollisionIfNeeded(p2);
		}
		p2.movePlayer();
	}

	public void addAttack(Attack attack) {
		add(attack);
		attacks.add(attack);
		revalidate();
		repaint();
	}

	private void attackLogic() {
		ArrayList<Attack> toRemove = new ArrayList<>();

		for (Attack attack : attacks) {
			if (attack.getLifeSpan() <= 0) {
				attack.setVisible(false);
				remove(attack);
				toRemove.add(attack); // Collect for later removal
			} else {
				attack.change();
				// player one hits player two
				if (attack.getPlayer().equals(p1) && !attack.getUsed() && attack.collides(p2)) {
					p2.hit(attack.getDamage(), attack.getKnockback(), attack.getCenterX(), attack.getCenterY());
					attack.use(); // prevents double hitting
				}
				// player two hits player one
				else if (attack.getPlayer().equals(p2) && !attack.getUsed() && attack.collides(p1)) {
					p1.hit(attack.getDamage(), attack.getKnockback(), attack.getCenterX(), attack.getCenterY());
					attack.use(); // prevents double hitting
				}
				attack.reduceLifeSpan();
			}
		}

		// Remove everything from the attacks after looping
		if (!toRemove.isEmpty()) {
			attacks.removeAll(toRemove);
			revalidate();
			repaint();
		}
	}

	private boolean isDead(Player player) {
		// check if the center of the player exits the screen
		return player.getCenterX() < 0 || player.getCenterX() > getFieldWidth() || player.getCenterY() < 0
				|| player.getCenterY() > getFieldHeight();
	}
	
	private void checkP1Death() {
		if(isDead(p1)) {
			p1.die();
		}
	}
	
	private void checkP2Death() {
		if(isDead(p2)) {
			p2.die();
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
		p1Attack();
		checkP1Death();
		p2Movement();
		p2Attack();
		checkP2Death();
		updateLabels();

		attackLogic();
	}
}