package rensyu13;

public class Wand {
	private String name;
	private double power;
	
	public double getPower() {
		return this.power;
	}
	
	public void setPower(double power) {
		if (power < 0.5 || power > 100.0) {
			throw new IllegalArgumentException
			    ("増幅率は0.5以上100以下です");
		}
		this.power = power;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		if (name.length() < 3) {
			throw new IllegalArgumentException
			    ("名前は3文字以上です");
		}
		this.name = name;
	}
}
