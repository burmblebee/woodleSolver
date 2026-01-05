import java.util.Iterator;
import java.util.Scanner;
import java.util.Vector;
import java.io.File;
import java.util.Collections;
import java.io.FileNotFoundException;

// https://play.woodle.today/unlimited

// SUCCESSES
// Patch in 13
// Emcee in 13
// Chafe in 24
// UPDATED LOGIC TO CHECK WORDS INSTEAD OF CHARACTERS
// Hyena in 5
// Leaky in 5
// Gusto in 6
// Shall in 4
// Erupt in 3
// Sewer in 6
// Slain in 3
// Shove in 6
// Canon in 6
// Movie in 4
// Cower in 7
// Racer in 3
// Penny in 4
// Offer in 7

public class Main {
    public static Vector<String> guesses = new Vector<>();
    public static Vector<Vector<Integer>> inputs = new Vector<>();
    public static boolean win = false;
    public static int guessNumber = 0;

    public static Vector<String> possibleWords = new Vector<>();

    public static void main(String[] args) throws FileNotFoundException {
        Scanner userInput = new Scanner(System.in);
        int input = 1;

        while(input == 1) {
            //Begin: Starting word: stare
            start();
            while (!win) {
                input();
                guess();
            }
            System.out.println("Yay! It took " + guessNumber + " guesses.");
            System.out.println("Type 0 to quit, 1 to play again.");
            input = userInput.nextInt();

        }
    }

    public static void start() throws FileNotFoundException {
        guessNumber = 0;
        guesses.clear();
        inputs.clear();

        guesses.add("stare");
        System.out.println("Starting word: Stare");
        possibleWords.clear();
        File words = new File("words.txt");
        Scanner sc = new Scanner(words);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            possibleWords.add(line);
        }
        Collections.shuffle(possibleWords);
        win = false;
    }

    public static void input() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the number of greens: ");
        int numGreens = input.nextInt();
        if (numGreens == 5) {
            win = true;
            return;
        }
        System.out.println("Please enter the number of yellows: ");
        int numYellows = input.nextInt();
        Vector<Integer> v = new Vector<>();
        v.add(numGreens);
        v.add(numYellows);
        inputs.add(v);
    }

    public static void guess() {
        if(win) return;
        System.out.println("Thinking...");

        Iterator<String> it = possibleWords.iterator();
        while(it.hasNext()) {
            String current = it.next();
            for(int i = 0; i < guesses.size(); i++) {
                int[] t = test(guesses.get(i), current);

                if (t[0] != inputs.get(i).get(0) ||
                        t[1] != inputs.get(i).get(1)) {
                    it.remove();
                    break;
                }
            }
        }

        if (possibleWords.isEmpty()) {
            System.out.println("The word does not exist in the database.");
            win = true;
            return;
        }

        String nextGuess = possibleWords.firstElement();
        guesses.add(nextGuess);
        possibleWords.remove(nextGuess);

        System.out.println("Guess: " + nextGuess);
        guessNumber++;
    }

    public static int[] test(String guess, String target) {
        int greens = 0;
        int[] g = new int[26];
        int[] t = new int[26];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == target.charAt(i)) greens++;
            g[guess.charAt(i) - 'a']++;
            t[target.charAt(i) - 'a']++;
        }

        int overlap = 0;
        for (int i = 0; i < 26; i++) {
            overlap += Math.min(g[i], t[i]);
        }

        return new int[]{greens, overlap - greens};
    }

//    public static void guess() {
//        if(win) return;
//        System.out.println("Thinking...");
//        int numGreens = inputs.get(guessNumber).get(0);
//        int numYellows = inputs.get(guessNumber).get(1);
//        String guess = guesses.get(guessNumber);
//
//        // Nothing -> Eliminate all letters.
//        if(numGreens == 0 && numYellows == 0) {
//            for(int i = 0; i < 5; i++) {
//                char c = guess.charAt(i);
//                eliminateAll(c);
//            }
//        }
//        if(numGreens > 0) {
//            for(int i = 0; i < 5; i++) {
//                possibleGreenChars.add(guess.charAt(i));
//            }
//        }
//        if(numYellows > 0) {
//            for(int i = 0; i < 5; i++) {
//                possibleYellowChars.add(guess.charAt(i));
//            }
//        }
//
//        // all yellow to all green w same letter eliminates that letter
//        if(numGreens == 0 && numYellows > 0) {
//            for(int i = 0; i < guesses.size()-2; i++) {
//                if((inputs.get(i).get(0) > 0) && (inputs.get(i).get(1) == 0)){
//                    for(int j = 0; j < 5; j++) {
//                        if(guesses.get(i).charAt(j) == guess.charAt(j)){
//                            eliminateAll(guess.charAt(j));
//                        }
//                    }
//                }
//            }
//        }
//        if(numGreens > 0 && numYellows == 0) {
//            for(int i = 0; i < guesses.size()-2; i++) {
//                if((inputs.get(i).get(1) > 0) && (inputs.get(i).get(0) == 0)){
//                    for(int j = 0; j < 5; j++) {
//                        if(guesses.get(i).charAt(j) == guess.charAt(j)){
//                            eliminateAll(guess.charAt(j));
//                        }
//                    }
//                }
//            }
//        }
//
//        Iterator<String> it = possibleWords.iterator();
//        String guessWord = "";
//        while(it.hasNext()) {
//            String current = it.next();
//            System.out.print(current + " ");
//            if(PossibleChars1.contains(current.charAt(0)) &&
//                    PossibleChars2.contains(current.charAt(1)) &&
//                    PossibleChars3.contains(current.charAt(2)) &&
//                    PossibleChars4.contains(current.charAt(3)) &&
//                    PossibleChars5.contains(current.charAt(4))) {
//                guessWord = current;
//                break;
//            } else {
//                it.remove();
//            }
//        }
//        System.out.println();
//        guesses.add(guessWord);
//        System.out.println("Guess: " + guessWord);
//        possibleWords.remove(guessWord);
//        guessNumber++;
//
//        if(guessNumber % 5 == 0) {
//            System.out.println("Eliminated: " + eliminateCount);
//            System.out.println("Possible Chars: ");
//            for(char c : PossibleChars1) {
//                System.out.print(c + " ");
//            }
//            System.out.println();
//        }
//    }
//
//    public static void eliminateAll(char c){
//        PossibleChars1.remove(Character.valueOf(c));
//        PossibleChars2.remove(Character.valueOf(c));
//        PossibleChars3.remove(Character.valueOf(c));
//        PossibleChars4.remove(Character.valueOf(c));
//        PossibleChars5.remove(Character.valueOf(c));
//        possibleGreenChars.remove(Character.valueOf(c));
//        possibleYellowChars.remove(Character.valueOf(c));
//        eliminateCount++;
//    }

}

// Starting word generation
// Take in input, greens and yellows
// Suggest word
// Repeat