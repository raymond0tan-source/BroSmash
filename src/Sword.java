public class Sword extends Weapon {
	private Player player;

	public Sword(Player player) {
		this.player = player;
	}

	private int damage = 5;
	private int lifespan = 2 * BroSmash.TICKS_PER_SECOND;

	@Override
	public Attack upAttack() {
		int width = 10;
		int height = 200;
		return new Attack(damage, // damage
				lifespan, // lifespan
				player.getCenterX() - width / 2, // posX
				player.getY() - height, // posY
				width, // width
				height, // height
				player // player
		);
	}

	@Override
	public Attack downAttack() {
		int width = 10;
		int height = 200;
		return new Attack(damage, // damage
				lifespan, // lifespan
				player.getCenterX() - width / 2, // posX
				player.getBottomY(), // posY
				width, // width
				height, // height
				player // player
		);
	}

	@Override
	public Attack leftAttack() {
		int width = 200;
		int height = 10;
		return new Attack(damage, // damage
				lifespan, // lifespan
				player.getX() - width, // posX
				player.getCenterY() - height / 2, // posY
				width, // width
				height, // height
				player // player
		);
	}

	@Override
	public Attack rightAttack() {
		int width = 200;
		int height = 10;
		return new Attack(damage, // damage
				lifespan, // lifespan
				player.getRightX(), // posX
				player.getCenterY() - height / 2, // posY
				width, // width
				height, // height
				player // player
		);
	}

	@Override
	public void act() {
		// TODO Auto-generated method stub
	}
}