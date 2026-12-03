package main;

public abstract class FloatToy extends Toy
                    implements Floatable {

	public FloatToy(String name) {
		super(name);
    }

	public void floats() {
		System.out.println
		    (this.name + "はぷかぷか浮かぶ");
	}
}
