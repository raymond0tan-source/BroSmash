import java.awt.Color;
/*
- Raymond Tan
- 2026-12-24
- Player class
 */

public class Player extends GameObject {

	private static final double DASH_STRENGTH = 15;
	private static final double DECELERATION = DASH_STRENGTH / 20;
	private static final double AIR_DECELERATION = DECELERATION * 0.25;
	private static final double SPEED = DASH_STRENGTH / 2;

	// dash counter in the air (4 dashes total)
	private static final int MAX_DASHES = 4;
	private int dashesRemaining = MAX_DASHES;

	// dash cooldown
	private static final int DASH_COOLDOWN = (int) (BroSmash.TICKS_PER_SECOND * .25); // .25 second dash cooldown
	private int curDashCooldown;

	// hitstun timer in ticks
	private int hitstunTimer;

	// player direction (might not need this later)
	private enum Direction {
		LEFT, RIGHT, UP, DOWN, STILL
	}

	// reference to the game and platform
	private BroSmash game;
	private Platform platform;

	// change in speed
	private double changeX;
	private double changeY;

	private boolean airborne = true;

	// determines how far a player gets sent after being hit
	private double damagePercent;

	private int hitstunTicks;

	/**
	 * - creates player (centered) at (posX,posY)
	 */
	public Player(BroSmash game, int posX, int posY, Platform platform, Color color) {
		this.game = game;
		this.platform = platform;
		int height = (int) (game.getFieldHeight() * .05); // height is 5% of field height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(color);

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

	@Override
	public void act() {
	}

	// movement on the ground
	public void runRight() {
		changeX = SPEED;
	}

	public void runLeft() {
		changeX = -SPEED;
	}

	public void standStill() {
		changeX = 0;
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
		changeY = changeY * .5 - DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
	}

	public void dashDown() {
		changeY = changeY * .5 + DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
	}

	public void dashRight() {
		changeX = changeX * .5 + DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
	}

	public void dashLeft() {
		changeX = changeX * .5 - DASH_STRENGTH;
		curDashCooldown = DASH_COOLDOWN;
		dashesRemaining--;
	}

	// air dash running (allows players to move in the air with no dashes, while
	// preserving momentum)
	public void airborneRunRight() {
		if (changeX < SPEED) {
			changeX = Math.min(SPEED, changeX + AIR_DECELERATION * 2);
		}
	}

	public void airborneRunLeft() {
		if (changeX > -SPEED) {
			changeX = Math.max(-SPEED, changeX - AIR_DECELERATION * 2);
		}
	}

	/**
	 * - @return airborne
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
	 * - Change character speed based on airborne deceleration
	 */
	public void airborneDeleceration() {
		changeY += DECELERATION; // gravity
		// gentle horizontal slowdown so air movement keeps momentum
		if (changeX > 0) {
			changeX = Math.max(0, changeX - AIR_DECELERATION);
		} else if (changeX < 0) {
			changeX = Math.min(0, changeX + AIR_DECELERATION);
		}
	}

	/**
	 * - moves player
	 */
	public void movePlayer() {
		setX(getX() + (int) changeX);
		setY(getY() + (int) changeY);
	}

	public int getHitstunTicks() {
		return hitstunTicks;
	}

	public boolean isInHitstun() {
		if (hitstunTimer > 0) {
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

	/**
	 * - player was hit
	 */
	public void hit(double damage, double knockback, int hitterX, int hitterY) {
		double centerX = getX() + getWidth() / 2.0;
		double centerY = getY() + getHeight() / 2.0;
		double dx = centerX - hitterX;
		double dy = centerY - hitterY;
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

		// stuns player by a tenth of the impulse in seconds or a max of three seconds
		hitstunTicks = (int) (Math.min(3, impulse / 10) * BroSmash.TICKS_PER_SECOND);
		System.out.println(hitstunTicks / BroSmash.TICKS_PER_SECOND);

	}

}