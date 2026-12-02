package exercises;

public class IfThen {
    public static void main(String[] args) {
        /* 🟢 Level 1: Warm-up */

        /*
            Exercise 1: Adult or not?
            Create an int age variable. If the age is greater than or equal to 18, print "You are an adult". Try it with different values (15, 18, 30).
         */

        int mariaAge = 21;
        int josueAge = 28;
        int diegoAge = 22;
        int jazminAge = 12;

        if (mariaAge >= 18) {
            IO.println("You are an adult");
        }


        /*
            Exercise 2: Is it raining?
            Create a boolean isRaining. If it's true, print "Take an umbrella ☔". Then change the if so it uses ! and prints "No umbrella needed today" when it's not raining.
         */

        boolean isRaining = false;

        if (!isRaining) {
            System.out.println("No umbrella needed today");
        }

        /*
            Exercise 3: Exact number
            Create an int secretNumber = 7 and an int guess. If they're equal, print "You got it!". If they're different (use !=), print "Keep trying".
         */

        int secretNumber = 7;

        int guess = -164;

        if (secretNumber == guess) {
            IO.println("You got it");
        }

        if (secretNumber != guess){
            IO.println("Keep trying");
        }

    }
}
