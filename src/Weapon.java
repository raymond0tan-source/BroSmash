
abstract class Weapon extends GameObject {
	// ensure that each weapon class has all four attacks
	public abstract Attack upAttack();
	public abstract Attack downAttack();
	public abstract Attack leftAttack();
	public abstract Attack rightAttack();
}
