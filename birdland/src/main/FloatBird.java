package main;

public abstract class FloatBird extends Bird
                          implements Floatable {

	public FloatBird(String name) {
		super(name);
    }
	
	public void floats() {
		System.out.println(this.name + "はスイスイ浮かぶ");
	}
}
