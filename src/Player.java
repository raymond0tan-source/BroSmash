import java.awt.Color;

public class Player extends GameObject {

	public static final int DECELERATION = 25;
	public static final int DASH_STRENGTH = 100;

	// player direction (might not need this later)
	private enum Direction {
		LEFT, RIGHT, UP, DOWN, STILL
	}

	// change in speed
	private double changeX;
	private double changeY;

	// reference to the game
	private BroSmash game;

	private boolean airborne = true;

	/**
	 * creates player (centered) at (posX,posY)
	 */
	public Player(BroSmash game, int posX, int posY) {
		this.game = game;
		int height = (int) (game.getHeight() * .15); // height is 15% of screen height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(Color.WHITE);

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

	@Override
	public void act() {
		setX((int) (getX() + changeX));
		setY((int) (getY() + changeY));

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
	 * @return airBorn
	 */
	public boolean getAirborne() {
		return airborne;
	}

	/**
	 * Change character speed based on airborne deceleration
	 */
	public void airborneDeleceration() {
		//changeY += DECELERATION;
		if (changeX > 0) {
			changeX = Math.max(0, changeX - DECELERATION);
		} else if (changeX < 0) {
			changeX = Math.min(0, changeX + DECELERATION);
		}
	}

}
