package main;

public class Main {

	public static void main(String[] args) {
		Matango m = new Matango();
		Dancer d = new Dancer("アサカ");
		d.attack(m);
		d.dance();
	}

}
