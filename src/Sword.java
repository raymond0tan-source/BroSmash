
public class Sword extends Weapon {
	private Player player;

	public Sword(Player player) {
		this.player = player;
	}

	@Override
	public Attack upAttack() {
		return new Attack(10, 2 * BroSmash.TICKS_PER_SECOND, player.getX(), player.getY(), 40, 40);

	}

	@Override
	public Attack leftAttack() {
		return new Attack(10, 2 * BroSmash.TICKS_PER_SECOND, player.getX(), player.getY(), 10, 10);
	}

	@Override
	public Attack rightAttack() {
		return new Attack(10, 2 * BroSmash.TICKS_PER_SECOND, player.getX(), player.getY(), 10, 10);
	}

	@Override
	public Attack downAttack() {
		return new Attack(10, 2 * BroSmash.TICKS_PER_SECOND, player.getX(), player.getY(), 10, 10);
	}

	@Override
	public void act() {
		// TODO Auto-generated method stub

	}

}
