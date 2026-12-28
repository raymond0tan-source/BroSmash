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

	/**
	 * constructor used to for stationary attacks
	 * 
	 * @param damage   damage
	 * @param lifeSpan lifespan
	 */
	public Attack(int damage, int lifespan, int posX, int posY, int width, int height) {
		this.damage = damage;
		knockback = damage;
		this.lifespan = lifespan;
		setSize(height, width);
		setX(posX - width / 2);
		setY(posY - height / 2);
		setColor(Color.ORANGE);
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
	

	@Override
	public void act() {

	}

}
