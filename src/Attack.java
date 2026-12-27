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
	
	
	//create size

	/**
	 * constructor used to for stationary attacks
	 * 
	 * @param damage
	 * @param lifeSpan
	 */
	public Attack(int damage, int lifespan) {
		this.damage = damage;
		knockback = damage;
		this.lifespan = lifespan;
		setColor(Color.RED);
	}
	

	@Override
	public void act() {

	}

}
