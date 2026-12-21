import java.awt.Color;

public class Player extends GameObject {

	// player direction
	private enum Direction {
		LEFT, RIGHT, UP, DOWN, STILL
	}

	// change in speed
	private double changeX;
	private double changeY = 1;

	private static final int JUMP_STRENGTH = 25;

	// reference to the game
	private BroSmash game;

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
		changeY += 1;

	}

	public void jump() {
		changeY = -JUMP_STRENGTH;
	}

}
