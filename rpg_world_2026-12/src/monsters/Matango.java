package monsters;

import characters.Character;

public class Matango extends Monster {
	private char suffix;

	public Matango(String name, int hp, char suffix) {
		super(name, hp);
		this.suffix = suffix;
	}

	@Override
	public void attack(Character c) {
		System.out.println
		    (this.getName() + this.suffix + "の毒攻撃");
		System.out.println
		     (c.getName() + "に5ポイントのダメージ");
		c.setHp(c.getHp() - 5);
	}

	public char getSuffix() {
		return suffix;
	}

	public void setSuffix(char suffix) {
		this.suffix = suffix;
	}

}
