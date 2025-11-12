import java.util.Arrays;
public class CheckYatzeeScore {
    
    
    
    // Checks for the number of times the value "value" appears in the int array "diceValues"
    private int checkNumberOfOccurences(int[] diceValues, int value) {
        int occurences = 0;
        for(int j = 0 ; j < 5 ; j++) {
            if(diceValues[j-1] == value) {
                occurences++;
            }
            
        }
        return occurences;
    }

    
    // Takes input "diceValues" representing the array of ints of dice rolls
    // and input "dots" which is representing which dice value you are checking for.
    // This is slightly redundant, however transforms "checkNumberOfOccurences()" 
    // from a private to a public funcition.
    public int checkDiceValues(int[] diceValues, int dots) {
        return checkNumberOfOccurences(diceValues, dots);
    }

    // Checks for #(represented as num) of a kind, assuming num is greater than half the length of "diceValues"
    public int checkNumOfAKind(int[] diceValues, int num) {
        for(int i = 1 ; i <= 6 ; i++) {
            int occurences = checkNumberOfOccurences(diceValues, i);
            
            if(occurences >= num) {
                return i * occurences;
            }
        }
        return 0;
        
    }

    



    public int checkFullHouse(int[] diceValues) {
        Boolean val2 = false; 
        int val3 = 0;
        for (int i = 1 ; i <= 6 ; i ++) {
            if(checkNumberOfOccurences(diceValues, i) == 3) {
                val3 = i;
                break;
            }
        }
        for (int i = 1 ; i <= 6 ; i++) {
            if(i == val3/3) {
                break;
            }
            if(checkNumberOfOccurences(diceValues, i) == 2) {
                val2 = true;
                break;
            }
        }
        if(val2 && val3 > 0) {
            return 25;
        }
        return 0;
    }


    // checks for straights of 
    public int checkStraight(int[] diceValues, int length) {
        int count = 0;
        int out = 0;
        Arrays.sort(diceValues);
        for(int i = 1 ; i < 5; i++) {
            if(diceValues[i] == diceValues[i - 1] + 1) {
                count++;
            }
            else if(diceValues[i] == diceValues[i - 1]);
            else{
                count = 0;
            }
            if(count == length) {
                for(int j = 0 ; i < length ; j++) {

                }
                break;
            }
        }
        return out;
    }

}
