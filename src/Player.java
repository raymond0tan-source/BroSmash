import java.awt.Color;

public class Player extends GameObject {

	private static final int DECELERATION = 3;
	private static final int DASH_STRENGTH = 30;
	private static final double SPEED = DASH_STRENGTH / 2;

	// dash counter in the air
	private static final int MAX_DASHES = 3;
	private int currentDashes = MAX_DASHES;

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

	private boolean canJump = false;
	private int jumpsRemaining;
	private boolean jumpKeyHeld = false;
	private boolean airborne = false;

	/**
	 * - - creates player (centered) at (posX,posY) with player number (1 or 2)
	 */
	public Player(BroSmash game, int posX, int posY, Platform platform, Color color) {
		this.game = game;
		this.platform = platform;
		int height = (int) (game.getHeight() * .10); // height is 10% of screen height
		int width = (int) (height * .65); // width is 65% of height
		setSize(width, height);
		setColor(color);

		setX(posX - width / 2);
		setY(posY - height / 2);

	}

//	private boolean isLeftPressed() {
//		if (playerNum == 2) { // left movement
//			return game.LeftKeyPressed();
//		} else {
//			return game.AKeyPressed();
//		}
//	}
//
//	private boolean isRightPressed() {
//		if (playerNum == 2) { // right movement
//			return game.RightKeyPressed();
//		} else {
//			return game.DKeyPressed();
//		}
//	}
//
//	private boolean isJumpPressed() {
//		if (playerNum == 2) { // jumping button
//			return game.UpKeyPressed();
//		} else {
//			return game.WKeyPressed();
//		}
//	}

	@Override
	public void act() {
//		// allow up to 2 jumps (or 1 if walked off), requiring jump key to be released
//		// between jumps
//		boolean jumpPressed = isJumpPressed();
//		if (jumpPressed && !jumpKeyHeld && jumpsRemaining > 0) {
//			changeY = -JUMP;
//			jumpsRemaining--;
//			canJump = jumpsRemaining > 0;
//			jumpKeyHeld = true;
//		} else if (!jumpPressed) {
//			jumpKeyHeld = false;
//		}
//
//		int prevLeft = getX();
//		int prevRight = getX() + getWidth();
//		int prevTop = getY();
//		int prevBottom = getY() + getHeight();
//		int nextX = (int) (getX() + changeX);
//		int nextY = (int) (getY() + changeY);
//
//		boolean onPlatformThisTick = false;
//
//		if (platform != null) {
//			int platLeft = platform.getX();
//			int platRight = platform.getX() + platform.getWidth();
//			int platTop = platform.getY();
//			int platBottom = platform.getY() + platform.getHeight();
//
//			boolean overlapXNext = nextX + getWidth() > platLeft && nextX < platRight;
//			boolean overlapYNext = nextY + getHeight() > platTop && nextY < platBottom;
//
//			// land on top when falling onto the top surface
//			if (changeY >= 0 && overlapXNext && prevBottom <= platTop + 6 && nextY + getHeight() >= platTop) {
//
//				nextY = platTop - getHeight();
//				changeY = 0;
//				jumpsRemaining = MAX_JUMPS;
//				onPlatformThisTick = true;
//
//			} else if (overlapXNext && overlapYNext) {
//				// hit bottom of platform while moving up
//				if (changeY < 0 && prevTop >= platBottom - 6) {
//					nextY = platBottom;
//					changeY = 0;
//				} else if (changeX > 0 && prevRight <= platLeft + 6) {
//					// hit left side of platform
//					nextX = platLeft - getWidth();
//					changeX = 0;
//				} else if (changeX < 0 && prevLeft >= platRight - 6) {
//					// hit right side of platform
//					nextX = platRight;
//					changeX = 0;
//				}
//			}
//		}
//
//		if (!onPlatformThisTick) {
//			airborne = true;
//			// walking off without using the first jump leaves only 1 mid-air jump
//			if (jumpsRemaining > 1) {
//				jumpsRemaining = 1;
//			}
//		} else {
//			airborne = false;
//		}
//
//		canJump = jumpsRemaining > 0;
//
//		setX(nextX);
//		setY(nextY);
//		// accelerate downward if going off platform next tick
//		changeY += GRAVITY;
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
	 * - @return airBorn
	 */
	public boolean getAirborne() {
		return airborne;
	}

	/**
	 * - Change character speed based on airborne deceleration
	 */
	public void airborneDeleceration() {
		changeY += DECELERATION;
		if (changeX > 0) {
			changeX = Math.max(0, changeX - DECELERATION);
		} else if (changeX < 0) {
			changeX = Math.min(0, changeX + DECELERATION);
		}
	}

	/**
	 * moves player
	 */
	public void movePlayer() {
		setX(getX() + (int) changeX);
		setY(getY() + (int) changeY);
	}
	
	/**
	 * runs platform logic
	 */
	public void runPlatformLogic(Platform platform) {
	}
	

	/**
	 * checks if player is on platform
	 */
	public boolean checkPlatform(Platform platform) {
		int prevLeft = getX();
		int prevRight = getX() + getWidth();
		int prevTop = getY();
		int prevBottom = getY() + getHeight();
		int nextX = (int) (getX() + changeX);
		int nextY = (int) (getY() + changeY);

		boolean onPlatformThisTick = false;

		if (platform != null) {
			int platLeft = platform.getX();
			int platRight = platform.getX() + platform.getWidth();
			int platTop = platform.getY();
			int platBottom = platform.getY() + platform.getHeight();

			boolean overlapXNext = nextX + getWidth() > platLeft && nextX < platRight;
			boolean overlapYNext = nextY + getHeight() > platTop && nextY < platBottom;

			// land on top when falling onto the top surface
			if (changeY >= 0 && overlapXNext && prevBottom <= platTop + 6 && nextY + getHeight() >= platTop) {

				nextY = platTop - getHeight();
				changeY = 0;
				jumpsRemaining = MAX_DASHES;
				onPlatformThisTick = true;

			} else if (overlapXNext && overlapYNext) {
				// hit bottom of platform while moving up
				if (changeY < 0 && prevTop >= platBottom - 6) {
					nextY = platBottom;
					changeY = 0;
				} else if (changeX > 0 && prevRight <= platLeft + 6) {
					// hit left side of platform
					nextX = platLeft - getWidth();
					changeX = 0;
				} else if (changeX < 0 && prevLeft >= platRight - 6) {
					// hit right side of platform
					nextX = platRight;
					changeX = 0;
				}
			}
		}
		return false; // change this later
	}

}