public class Pistol extends Weapon {
	private Player player;

	public Pistol(Player player) {
		this.player = player;
	}

	private int speed = 10;
	private int size = 5;
	private int damage = 5;
	private int lifespan = 2 * BroSmash.TICKS_PER_SECOND;

	@Override
	public Attack upAttack() {
		return new Attack(damage, // damage
				damage, // knockback
				lifespan, // lifespan
				player.getCenterX() - size / 2, // posX
				0, // changeX
				player.getY() - size, // posY
				-speed, // changeY
				size, // width
				0, // changeWidth
				size, // height
				0, // changeHeight
				player // player
		);
	}

	@Override
	public Attack downAttack() {
		return new Attack(damage, // damage
				damage, // knockback
				lifespan, // lifespan
				player.getCenterX() - size / 2, // posX
				0, // changeX
				player.getBottomY(), // posY
				speed, // changeY
				size, // width
				0, // changeWidth
				size, // height
				0, // changeHeight
				player // player
		);
	}

	@Override
	public Attack leftAttack() {
		return new Attack(damage, // damage
				damage, // knockback
				lifespan, // lifespan
				player.getX() - size, // posX
				-speed, // changeX
				player.getCenterY() - size / 2, // posY
				0, // changeY
				size, // width
				0, // changeWidth
				size, // height
				0, // changeHeight
				player // player
		);
	}

	@Override
	public Attack rightAttack() {
		return new Attack(damage, // damage
				damage, // knockback
				lifespan, // lifespan
				player.getRightX(), // posX
				speed, // changeX
				player.getCenterY() - size / 2, // posY
				0, // changeY
				size, // width
				0, // changeWidth
				size, // height
				0, // changeHeight
				player // player
		);
	}

	@Override
	public void act() {
		// TODO Auto-generated method stub
	}

}