
abstract class Weapon extends GameObject {
	// ensure that each weapon class has all four attacks
	public abstract Attack upAttack();
	public abstract Attack leftAttack();
	public abstract Attack rightAttack();
	public abstract Attack downAttack();

}
