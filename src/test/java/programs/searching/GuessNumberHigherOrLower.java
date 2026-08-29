package programs.searching;

/**
 * LeetCode 374: Guess Number Higher or Lower
 * We are playing the Guess Game. The game is as follows:
 * I pick a number from 1 to n. You have to guess which number I picked.
 * Every time you guess wrong, I will tell you whether the number I picked is higher or lower than your guess.
 */
public class GuessNumberHigherOrLower {
    
    private int pickedNumber;
    
    public GuessNumberHigherOrLower(int picked) {
        this.pickedNumber = picked;
    }
    
    // Simulates the API guess(int num)
    private int guess(int num) {
        if (num == pickedNumber) return 0;
        return num < pickedNumber ? 1 : -1;
    }
    
    public int guessNumber(int n) {
        int left = 1;
        int right = n;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int result = guess(mid);
            
            if (result == 0) {
                return mid;
            } else if (result == 1) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }

    public static void main(String[] args) {
        // Test with picked number = 6
        GuessNumberHigherOrLower game = new GuessNumberHigherOrLower(6);
        System.out.println("Guessed number for n=10: " + game.guessNumber(10)); // 6
        
        // Test with picked number = 1
        GuessNumberHigherOrLower game2 = new GuessNumberHigherOrLower(1);
        System.out.println("Guessed number for n=1: " + game2.guessNumber(1)); // 1
        
        // Test with picked number = 2
        GuessNumberHigherOrLower game3 = new GuessNumberHigherOrLower(2);
        System.out.println("Guessed number for n=2: " + game3.guessNumber(2)); // 2
    }
}
