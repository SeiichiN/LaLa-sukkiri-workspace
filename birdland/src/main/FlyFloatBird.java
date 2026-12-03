package main;

public abstract class FlyFloatBird extends Bird 
                  implements Flyable, Floatable {

	public FlyFloatBird(String name) {
		super(name);
    }

	@Override
	public void floats() {
		System.out.println(this.name + "はスイスイ浮かぶ");
	}

	@Override
	public void fly() {
		System.out.println(this.name + "はバサバサ飛ぶ");
	}

}
