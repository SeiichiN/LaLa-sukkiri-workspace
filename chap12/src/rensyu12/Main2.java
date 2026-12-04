package rensyu12;

public class Main2 {

	public static void main(String[] args) {
		
		Y[] xx = new Y[2];
		xx[0] = new A();
		xx[1] = new B();
		for (Y i : xx) {
			i.b();
		}
	}

}
