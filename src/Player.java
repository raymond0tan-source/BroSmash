import java.awt.Color;

public class Player extends GameObject {

	private static final int DASH_STRENGTH = 10;
	private static final int DECELERATION = DASH_STRENGTH / 10;
	private static final double SPEED = DASH_STRENGTH / 2;
	private static final double GRAVITY = 1.2;
	private static final double JUMP_SPEED = 18;

	// dash counter in the air
	private static final int MAX_DASHES = 3;
	private int dashesRemaining = MAX_DASHES;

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

	/**
- - - creates player (centered) at (posX,posY)
	 */
	public Player(BroSmash game, int posX, int posY, Platform platform, Color color) {
		this.game = game;
		this.platform = platform;
		int height = (int) (game.getFieldHeight() * .10); // height is 10% of field height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(color);

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

	@Override
	public void act() {
		// Platform and movement logic are coordinated through BroSmash and Platform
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

	public void jump() {
		changeY = -JUMP_SPEED;
		airborne = true;
	}

	// Change movement directions in the air
	public void dashUp() {
		changeY = changeY * .25 - DASH_STRENGTH;
	}

	public void dashDown() {
		changeY = changeY * .25 + DASH_STRENGTH;
	}

	public void dashRight() {
		changeX = changeX * .25 + DASH_STRENGTH;
	}

	public void dashLeft() {
		changeX = changeX * .25 - DASH_STRENGTH;
	}

	/**
- - @return airborne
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

	/**
- - Change character speed based on airborne deceleration
	 */
	public void airborneDeleceration() {
		if (changeX > 0) {
			changeX = Math.max(0, changeX - DECELERATION);
		} else if (changeX < 0) {
			changeX = Math.min(0, changeX + DECELERATION);
		}
	}

	/**
- - moves player and applies gravity
	 */
	public void movePlayer() {
		setX(getX() + (int) changeX);
		setY(getY() + (int) changeY);

		// Assume airborne until platform logic confirms player is standing on top
		airborne = true;
		changeY += GRAVITY;
	}

}