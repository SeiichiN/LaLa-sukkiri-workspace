package monsters;

import characters.Character;

public class Goblin extends Monster {

	public Goblin(String name, int hp) {
		super(name, hp);
	}

	@Override
	public void attack(Character c) {
		System.out.println
		    (this.getName() + "は斧を振り上げた");
		System.out.println
		    (c.getName() + "に5ポイントのダメージ");
		c.setHp(c.getHp() - 5);
	}

}
