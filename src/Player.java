import java.awt.Color;

public class Player extends GameObject {

<<<<<<< HEAD
	private static final double SPEED = 7;
	private static final double GRAVITY = 1.2;
	private static final double JUMP = 18;
	
	// player direction
=======
	public static final int DECELERATION = 25;
	public static final int DASH_STRENGTH = 100;

	// player direction (might not need this later)
>>>>>>> branch 'main' of https://github.com/raymond0tan-source/BroSmash
	private enum Direction {
		LEFT, RIGHT, UP, DOWN, STILL
	}

<<<<<<< HEAD
	private static final int JUMP_STRENGTH = 25;
=======
	// change in speed
	private double changeX;
	private double changeY;
>>>>>>> branch 'main' of https://github.com/raymond0tan-source/BroSmash

	// reference to the game and platform
	private BroSmash game;
	private Platform platform;
	// change in speed
	private double changeX;
	private double changeY;
	private boolean canJump = false;

	private boolean airborne = true;

	/**
- creates player (centered) at (posX,posY)
	 */
	public Player(BroSmash game, int posX, int posY, Platform platform) {
		this.game = game;
		this.platform = platform;
		int height = (int) (game.getHeight() * .15); // height is 15% of screen height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(Color.WHITE);

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

	@Override
	public void act() {
<<<<<<< HEAD
		changeX = 0;
		if (game.AKeyPressed()) { //move left
			changeX = -SPEED;
		} if (game.DKeyPressed()) { //move right
			changeX = SPEED;
		} if (game.WKeyPressed() && canJump == true) { 
			changeY = -JUMP;
			canJump = false; //cannot double jump
		}

		//update position and add gravity
		int prevBottom = getY() + getHeight();
		int nextX = (int) (getX() + changeX);
		int nextY = (int) (getY() + changeY);

		canJump = false;
		if (platform != null && changeY >= 0) { //check for platform if moving downward and platform exists
			//check if the player touches the platform horizontally or vertically
			boolean hitX = nextX + getWidth() > platform.getX() && nextX < platform.getX() + platform.getWidth();
			boolean hitTop = prevBottom <= platform.getY() + 5 && (nextY + getHeight()) >= platform.getY();
			if (hitX == true && hitTop == true) {
				nextY = platform.getY() - getHeight(); //stay on the platform
				changeY = 0;
				canJump = true;// enable jumping
			}
		}

		setX(nextX);
		setY(nextY);
		//accelerate downward if going off platform next tick
		changeY += GRAVITY;
=======
		setX((int) (getX() + changeX));
		setY((int) (getY() + changeY));
>>>>>>> branch 'main' of https://github.com/raymond0tan-source/BroSmash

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