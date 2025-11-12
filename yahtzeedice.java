
public class yahtzeedice {
	private die[] dice = new die[5];
	
	public yahtzeedice(int faces) {
		for (int i = 0; i < 5; i = i + 1) {
			dice[i] = new die(faces);
		}
	}
	
	public yahtzeedice() {
		for (int i = 0; i < 5; i = i + 1) {
			dice[i] = new die();
		}
	}
	
	public int roll() {
		int value = 0;
		int currentroll;
		for (int i = 0; i < 5; i = i + 1) {
			currentroll = dice[i].roll();
			value = value + currentroll;
			dice[i].setCurrentValue(currentroll);
		}
		return value;
	}
	
	public die[] getDice() {
		return dice;
	}
	
	public int[] getDiceValues() {
		int[] values = new int[5];
		for (int i = 0; i < 5; i = i + 1) {
			values[i] = dice[i].getCurrentValue();
		}
		return values;
	}
	
	public String toString() {
		String returnstring = "\n";
		for (int i = 0; i < dice.length; i = i + 1) {
			returnstring = returnstring + "dice #" + (int) (i + 1) + " " + dice[i].toString() + "\n";
		}
		return returnstring;
	}
	
	public void hold(boolean[] holdValues) {
		for (int i = 0; i < 5; i = i + 1) {
			if(holdValues[i] == false) {
				dice[i].roll();
				System.out.println("rerolled");
			}
		}
	}
	
}
