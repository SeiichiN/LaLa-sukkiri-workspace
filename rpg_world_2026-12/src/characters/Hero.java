package characters;

import monsters.Monster;

public class Hero extends Character {
	private Sword sword;
	
	public Hero(String name, int hp) {
		super(name, hp);
	}

	@Override
	public void attack(Monster m) {
		System.out.println
		  (this.getName() + "は" + this.sword.getName() + "で攻撃した！");
		System.out.println
		  (this.sword.getDamage() + "のダメージ");
		m.setHp(m.getHp() - this.sword.getDamage());
	}

	public Sword getSword() {
		return sword;
	}

	public void setSword(Sword sword) {
		this.sword = sword;
	}

}
