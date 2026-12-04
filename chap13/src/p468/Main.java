package p468;

public class Main {

	public static void main(String[] args) {
		
		Hero h = new Hero();
		h.setName("ミナト");
		Inn inn = new Inn();
		inn.checkIn(h);
		
		Matango m = new Matango();
		h.attack(m);
		
		King king = new King();
		king.talk(h);

	}

}
