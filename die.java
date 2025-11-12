
public class die {
	// instance variables
	private int faces;
	private int currentValue;
	
	// constructors
	public die() {
		faces = 6;
		roll();
	}
	
	public die(int faces) {
		this.faces = faces;
		roll();
	}
	
	// instance methods
	public int roll() {
		currentValue = (int) (Math.random() * faces) + 1;
		return currentValue;
	}
	
	// toString
	@Override
	public String toString() {
		return "die [faces=" + faces + ", currentValue=" + currentValue + "]";
	}

	// getters and setters
	public int getFaces() {
		return faces;
	}


	public void setFaces(int faces) {
		this.faces = faces;
	}


	public int getCurrentValue() {
		return currentValue;
	}


	public void setCurrentValue(int currentValue) {
		this.currentValue = currentValue;
	}
	

	
}
