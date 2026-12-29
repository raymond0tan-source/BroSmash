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

	private Player player; // attacker

	private boolean used;

	/**
	 * constructor used to for stationary attacks
	 * 
	 * @param damage   damage
	 * @param lifeSpan lifespan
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

	public int getCenterX() {
		return getX() - getWidth() / 2;
	}

	public int getCenterY() {
		return getX() - getWidth() / 2;
	}

	public boolean getUsed() {
		return used;
	}

	public void use() {
		used = true;
	}

	@Override
	public void act() {

	}

}
