package p487;

public class Main {

	public static void main(String[] args) {
		Pet pet = new Pet();
		pet.setName("ポチ");
		Person p = new Person();
		p.setName("太郎");
		p.setPet(pet);

	}

}
