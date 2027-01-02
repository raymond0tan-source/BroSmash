import java.awt.Color;

public class Attack extends GameObject {
	// damage done by attack
	private int damage;

	// how far the player gets sent back
	private int knockback;

	// how long the attack lasts
	private int lifespan;

	// changes in object size and position
	private int changeX;
	private int changeY;
	private int changeWidth;
	private int changeHeight;

	// second degree change
	private int changeXPrime;
	private int changeYPrime;
	private int changeWidthPrime;
	private int changeHeightPrime;

	private Player player; // attacker

	private boolean used;

	/**
	 * - constructor used to for stationary attacks - - @param damage damage
	 * - @param lifeSpan lifespan
	 */
	public Attack(int damage, int lifespan, int posX, int posY, int width, int height, Player player) {
		this.damage = damage;
		knockback = damage;
		this.lifespan = lifespan;
		setSize(width, height);
		setX(posX);
		setY(posY);
		setColor(Color.ORANGE);
		this.player = player;
	}

	public Attack(int damage, int knockback, int lifespan, int posX, int changeX, int posY, int changeY, int width,
			int changeWidth, int height, int changeHeight, Player player) {
		this.damage = damage;
		this.knockback = knockback;
		this.lifespan = lifespan;
		setSize(width, height);
		setX(posX);
		setY(posY);
		this.changeX = changeX;
		this.changeY = changeY;
		this.changeHeight = changeHeight;
		this.changeWidth = changeWidth;
		setColor(Color.ORANGE);
		this.player = player;
	}

	public void reduceLifeSpan() {
		lifespan--;
	}

	public int getLifeSpan() {
		return lifespan;
	}

	public int getDamage() {
		return damage;
	}

	public int getKnockback() {
		return knockback;
	}

	public Player getPlayer() {
		return player;
	}

	public boolean getUsed() {
		return used;
	}

	public void use() {
		used = true;
	}

	public void change() {
		// change size while ensuring that it doesn't become negative
		setSize(Math.max(1, getWidth() + changeWidth), Math.max(1, getHeight() + changeHeight));
		setX(getX() + changeX - changeWidth / 2);
		setY(getY() + changeY - changeHeight / 2);

		// changes
		changeX += changeXPrime;
		changeY += changeYPrime;
		changeHeight += changeHeightPrime;
		changeWidth += changeWidthPrime;
	}

	@Override
	public void act() {

	}

}