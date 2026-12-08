package p482;

public class Main {

	public static void main(String[] args) {
		Sword sword = new Sword();
		sword.setName("炎の剣");
		sword.setDamage(10);
		Hero h = new Hero("ミナト");
		String name = "あさか";
		h.setName(name);
		h.setSword(sword);

	}

}
