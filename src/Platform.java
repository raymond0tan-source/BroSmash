import java.awt.Color;
import java.awt.Graphics;

public class Platform extends GameObject {

	private static final double BOUNCE_FACTOR = 0.75;

	public Platform(int x, int y, int width, int height) {
		setX(x);
		setY(y);
		setSize(width, height);
		setColor(Color.GRAY);
	}

	public void paint(Graphics g) {
		g.setColor(c);
		g.fillRect(0, 0, getWidth(), getHeight());
	}

	@Override
	public void act() {

	}

	/**
- checks if a player is touching or landing on this platform
	 */
	public boolean isTouchingPlayer(Player p) {
		if (p == null) {
			return false;
		}

		int nextX = p.getX() + (int) p.getChangeX();
		int nextY = p.getY() + (int) p.getChangeY();

		int platLeft = getX();
		int platRight = getX() + getWidth();
		int platTop = getY();
		int platBottom = getY() + getHeight();

		boolean touchesHorizontally = nextX + p.getWidth() > platLeft && nextX < platRight;
		boolean touchesVertically = nextY + p.getHeight() > platTop && nextY < platBottom;

		if (touchesHorizontally && touchesVertically) {
			p.setAirborne(false);
			return true;
		} else {
			p.setAirborne(true);
			return false;
		}
	}

	/**
- runs platform collision logic for a player (moves player up when landing on
- top, or bounces if in hitstun)
	 */
	public void handlePlayerCollision(Player p) {
		if (p == null) {
			return;
		}

		int prevLeft = p.getX();
		int prevRight = p.getX() + p.getWidth();
		int prevTop = p.getY();
		int prevBottom = p.getY() + p.getHeight();

		int nextX = p.getX() + (int) p.getChangeX();
		int nextY = p.getY() + (int) p.getChangeY();

		int platLeft = getX();
		int platRight = getX() + getWidth();
		int platTop = getY();
		int platBottom = getY() + getHeight();

		boolean overlapXNext = nextX + p.getWidth() > platLeft && nextX < platRight;
		boolean overlapYNext = nextY + p.getHeight() > platTop && nextY < platBottom;

		// if player is falling onto top of platform
		if (p.getChangeY() >= 0 && overlapXNext && prevBottom <= platTop + 6 && nextY + p.getHeight() >= platTop) {
			p.setY(platTop - p.getHeight());
			if (p.isInHitstun()) {
				// bounce upward off the top of the platform
				p.setChangeY(-Math.abs(p.getChangeY()) * BOUNCE_FACTOR);
				p.setAirborne(true);
			} else {
				p.setChangeY(0);
			}
		} else if (overlapXNext && overlapYNext) {
			if (p.getChangeY() < 0 && prevTop >= platBottom - 6) {
				// hit underside of platform while moving up
				p.setY(platBottom);
				if (p.isInHitstun()) {
					// bounce downward off underside
					p.setChangeY(Math.abs(p.getChangeY()) * BOUNCE_FACTOR);
				} else {
					p.setChangeY(0);
				}
			} else if (p.getChangeX() > 0 && prevRight <= platLeft + 6) {
				// hit left side of platform
				p.setX(platLeft - p.getWidth());
				if (p.isInHitstun()) {
					// bounce back to the left
					p.setChangeX(-Math.abs(p.getChangeX()) * BOUNCE_FACTOR);
				} else {
					p.setChangeX(0);
				}
			} else if (p.getChangeX() < 0 && prevLeft >= platRight - 6) {
				// hit right side of platform
				p.setX(platRight);
				if (p.isInHitstun()) {
					// bounce back to the right
					p.setChangeX(Math.abs(p.getChangeX()) * BOUNCE_FACTOR);
				} else {
					p.setChangeX(0);
				}
			}
		}
	}

}