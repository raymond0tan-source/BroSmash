
abstract class Weapon extends GameObject {
	// ensure that each weapon class has all four attacks
	public abstract void upAttack();
	public abstract void leftAttack();
	public abstract void rightAttack();
	public abstract void downAttack();

}
