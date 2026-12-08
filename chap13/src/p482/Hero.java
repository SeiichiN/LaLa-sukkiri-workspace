package p482;

public class Hero {
	private String name;
	private int hp;
	private Sword sword;

	public Hero(String name) {
		this.name = name;
		this.hp = 100;
	}
	
	public void setName(String name) {
		if (name == null) {
			throw new IllegalArgumentException
			    ("名前がnullである。処理を中断");
		}
		if (name.length() <= 1) {
			throw new IllegalArgumentException
			    ("名前が短か過ぎる。処理を中断");
		}
		if (name.length() >= 8) {
			throw new IllegalArgumentException
		    ("名前が長過ぎる。処理を中断");
		}
		this.name = name;
	}
	public String getName() {
		return this.name;
	}
	public int getHp() {
		return this.hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	public Sword getSword() {
		return this.sword;
	}
	public void setSword(Sword sword) {
		this.sword = sword;
		System.out.println(this.name + "は" 
		    + this.sword.getName() + "を装備した");
	}

}
