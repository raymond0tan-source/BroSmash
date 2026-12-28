
public class Sword extends Weapon {
	private BroSmash game;
	private Player player;

	public Sword(BroSmash game, Player player) {
		this.game = game;
		this.player = player;
	}

	@Override
	public void upAttack() {
		Attack upAttack = new Attack(10, 2 * game.TICKS_PER_SECOND, player.getX(), player.getY(),10,10);
		
	}

	@Override
	public void leftAttack() {
		// TODO Auto-generated method stub

	}

	@Override
	public void rightAttack() {
		// TODO Auto-generated method stub

	}

	@Override
	public void downAttack() {
		// TODO Auto-generated method stub

	}

	@Override
	public void act() {
		// TODO Auto-generated method stub

	}

}
