public class Sword extends Weapon {
	private Player player;

	public Sword(Player player) {
		this.player = player;
	}

	@Override
	public Attack upAttack() {
		int width = 10;
		int height = 200;
		return new Attack(2, 2 * BroSmash.TICKS_PER_SECOND, player.getCenterX() - width / 2, player.getY() - height,
				width, height, player);
	}

	@Override
	public Attack downAttack() {
		int width = 10;
		int height = 200;
		return new Attack(2, 2 * BroSmash.TICKS_PER_SECOND, player.getCenterX() - width / 2, player.getBottomY(), width,
				height, player);
	}

	@Override
	public Attack leftAttack() {
		int width = 200;
		int height = 10;
		return new Attack(2, 2 * BroSmash.TICKS_PER_SECOND, player.getX() - width, player.getCenterY() - height / 2,
				width, height, player);
	}

	@Override
	public Attack rightAttack() {
		int width = 200;
		int height = 10;
		return new Attack(2, 2 * BroSmash.TICKS_PER_SECOND, player.getRightX(), player.getCenterY() - height / 2, width,
				height, player);
	}

	@Override
	public void act() {
		// TODO Auto-generated method stub
	}
}