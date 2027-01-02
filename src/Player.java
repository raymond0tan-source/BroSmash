import java.awt.Color;
/*
- Raymond Tan
- 2026-12-24
- Player class
 */

public class Player extends GameObject {

	private static final double DASH_STRENGTH = 20;
	private static final double DECELERATION = DASH_STRENGTH / 25;
	private static final double GRAVITY = 1;
	private static final double MOMENTUM_PRESERVED = 0.2;
	private static final double SPEED = DASH_STRENGTH / 2;

	// dash counter in the air (4 dashes total)
	private static final int MAX_DASHES = 4;
	private int dashesRemaining = MAX_DASHES;

	// dash cooldown
	private static final int DASH_COOLDOWN = (int) (BroSmash.TICKS_PER_SECOND * .25); // .25 second dash cooldown
	private int curDashCooldown;

	// sword attack cooldown (1 second)
	private static final int ATTACK_COOLDOWN = BroSmash.TICKS_PER_SECOND;
	private int curAttackCooldown;

	// player direction (might not need this later)
	private enum Directions {
		LEFT, RIGHT, UP, DOWN, STILL
	}

	Directions direction = Directions.STILL;

	// reference to the game and platform
	private BroSmash game;
	private Platform platform;
	
	// starting position
	final int START_X;
	final int START_Y;

	// change in speed
	private double changeX;
	private double changeY;

	private boolean airborne = true;

	// determines how far a player gets sent after being hit
	private double damagePercent;

	private int hitstunTicks;

	// weapons
	Weapon weaponOne = new Sword(this);
	Weapon weaponTwo = new Pistol(this);
	Weapon weaponThree = new Fist(this);
	
	// lives
	private int lives = BroSmash.STARTING_LIVES;

	/**
	 * - - creates player (centered) at (posX,posY)
	 */
	public Player(BroSmash game, int posX, int posY, Platform platform, Color color) {
		this.game = game;
		this.platform = platform;
		int height = (int) (game.getFieldHeight() * .05); // height is 5% of field height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(color);
		START_X = posX;
		START_Y = posY;

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

	@Override
	public void act() {
		if (curAttackCooldown > 0) {
			curAttackCooldown--;
		}
	}

	// movement on the ground
	public void runRight() {
		changeX = SPEED;
		direction = Directions.RIGHT;
	}

	public void runLeft() {
		changeX = -SPEED;
		direction = Directions.LEFT;
	}

	public void standStill() {
		changeX = 0;
		direction = Directions.STILL;
	}

	// dash cooldown
	public void reduceDashCooldown() {
		curDashCooldown--;
	}

	public int getCurDashCooldown() {
		return curDashCooldown;
	}

	// dashes remaining
	public void resetDashesRemaining() {
		dashesRemaining = MAX_DASHES;
	}

	public int getDashesRemaining() {
		return dashesRemaining;
	}

	// dash movement
	public void dashUp() {
		changeY = changeY * MOMENTUM_PRESERVED - DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
		direction = Directions.UP;
	}

	public void dashDown() {
		changeY = changeY * MOMENTUM_PRESERVED + DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
		direction = Directions.DOWN;
	}

	public void dashRight() {
		changeX = changeX * MOMENTUM_PRESERVED + DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
		direction = Directions.RIGHT;
	}

	public void dashLeft() {
		changeX = changeX * MOMENTUM_PRESERVED - DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
		direction = Directions.LEFT;
	}

	// air dash running (allows players to move in the air with no dashes, while
	// preserving momentum)
	public void airborneRunRight() {
		changeX = Math.max(changeX, SPEED / 2);
		direction = Directions.RIGHT;
	}

	public void airborneRunLeft() {
		changeX = Math.min(changeX, -SPEED / 2);
		direction = Directions.LEFT;
	}

	public void airborneRunDown() {
		changeY = Math.max(changeY, SPEED / 2);
		direction = Directions.DOWN;
	}

	/**
	 * - - @return airborne
	 */
	public boolean getAirborne() {
		return airborne;
	}

	public void setAirborne(boolean airborne) {
		this.airborne = airborne;
	}

	public double getChangeX() {
		return changeX;
	}

	public void setChangeX(double changeX) {
		this.changeX = changeX;
	}

	public double getChangeY() {
		return changeY;
	}

	public void setChangeY(double changeY) {
		this.changeY = changeY;
	}

	public double getDamagePercent() {
		return damagePercent;
	}

	/**
	 * - - Change character speed based on airborne deceleration
	 */
	public void airborneDeleceration() {
		changeY += GRAVITY; // gravity
		// slowdown the character if the dash up
		if (changeY < -SPEED) {
			changeY += DECELERATION;
		}
		// gentle horizontal slowdown so air movement keeps momentum
		if (changeX > 0) {
			changeX = Math.max(0, changeX - DECELERATION);
		} else if (changeX < 0) {
			changeX = Math.min(0, changeX + DECELERATION);
		}
	}

	/**
	 * - - moves player
	 */
	public void movePlayer() {
		setX(getX() + (int) changeX);
		setY(getY() + (int) changeY);
	}

	public int getHitstunTicks() {
		return hitstunTicks;
	}

	public boolean isInHitstun() {
		if (hitstunTicks > 0) {
			return true;
		} else {
			return false;
		}
	}

	public void reduceHitstun() {
		if (hitstunTicks > 0) {
			hitstunTicks--;
		}
	}

	public void attackOne() {
		if (curAttackCooldown > 0) {
			return;
		}

		if (direction == Directions.STILL || direction == Directions.UP) {
			game.addAttack(weaponOne.upAttack());
		} else if (direction == Directions.DOWN) {
			game.addAttack(weaponOne.downAttack());
		} else if (direction == Directions.LEFT) {
			game.addAttack(weaponOne.leftAttack());
		} else if (direction == Directions.RIGHT) {
			game.addAttack(weaponOne.rightAttack());
		}

		curAttackCooldown = ATTACK_COOLDOWN;
	}

	public void attackTwo() {
		if (curAttackCooldown > 0) {
			return;
		}

		if (direction == Directions.STILL || direction == Directions.UP) {
			game.addAttack(weaponTwo.upAttack());
		} else if (direction == Directions.DOWN) {
			game.addAttack(weaponTwo.downAttack());
		} else if (direction == Directions.LEFT) {
			game.addAttack(weaponTwo.leftAttack());
		} else if (direction == Directions.RIGHT) {
			game.addAttack(weaponTwo.rightAttack());
		}

		curAttackCooldown = ATTACK_COOLDOWN;
	}

	public void attackThree() {
		if (curAttackCooldown > 0) {
			return;
		}

		if (direction == Directions.STILL || direction == Directions.UP) {
			game.addAttack(weaponThree.upAttack());
		} else if (direction == Directions.DOWN) {
			game.addAttack(weaponThree.downAttack());
		} else if (direction == Directions.LEFT) {
			game.addAttack(weaponThree.leftAttack());
		} else if (direction == Directions.RIGHT) {
			game.addAttack(weaponThree.rightAttack());
		}

		curAttackCooldown = ATTACK_COOLDOWN;
	}

	/**
	 * - - player was hit
	 */
	public void hit(double damage, double knockback, int hitterX, int hitterY) {
		double dx = getCenterX() - hitterX;
		double dy = getCenterY() - hitterY;
		// send other character up if on top of each other
		if (dx == 0 && dy == 0) {
			dy = -1;
		}
		double angle = Math.atan2(dy, dx); // launches away from the hitter
		damagePercent += damage / 100.0;
		double impulse = knockback * (1.0 + damagePercent);

		// launches the player
		changeX += Math.cos(angle) * impulse;
		changeY += Math.sin(angle) * impulse;

		// ensures the player isn't stuck to the ground
		airborne = true;

		// stuns player by a tenth of the impulse in seconds or a max of three seconds
		hitstunTicks = (int) (Math.min(3, impulse / 10) * BroSmash.TICKS_PER_SECOND);
	}
	
	/**
	 * reset the players stats once they die
	 */
	public void die() {
		lives--;
		setX(START_X);
		changeX = 0;
		setY(START_Y);
		changeY = 0;
		damagePercent = 0;
		
	}

	public int getLives() {
		return lives;
	}
	

}