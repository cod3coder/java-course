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

        /* 🟡 Level 2: Combining conditions */

        /*
            Exercise 4: Movie entrance
            You have int age and boolean hasTicket. The person can only get in if they're 18 or older AND have a ticket. Print "You can go in 🎬".
         */

        int ximenaAge = 19;
        boolean hastTicket = true;

        if (hastTicket && ximenaAge >= 18) {
            System.out.println("You can go in 🎬");
        }

        /*
            Exercise 5: Weekend
            You have boolean isSaturday and boolean isSunday. If it's Saturday or Sunday, print "It's the weekend!".
         */

        boolean isSaturday = true;
        boolean isSunday = true;

        if (isSaturday || isSunday) {
            IO.println("It's the weekend!");
        }

        /*
            Exercise 6: Temperature range
            Create an int temperature. If it's between 18 and 25 (both included), print "Perfect weather 😎".
         */

        int temperature = 23;

        if (temperature >= 18 && temperature <= 25) {
            IO.println("Perfect weather 😎");
        }

        /*
            Exercise 7: Discount
            You have int purchaseTotal and boolean isMember. There's a discount if the purchase is over 100 or the person is a member, but never if the purchase is 0. Print "You get a discount".
            (Hint: you'll need &&, || and parentheses.)
         */

        int purchaseTotal = 50;
        boolean isMember = true;

        if (purchaseTotal > 0 && (purchaseTotal > 100 || isMember)) {
            IO.println("You get a discount");
        }

        /*🟠 Level 3: Ternary operator */

        /*
            Exercise 8: High or low
            Create an int level. Using a ternary, store "High level" in a String if level > 50, otherwise "Low level". Print it.
         */

        int level = 4;
        String sLevel = (level > 50) ? "High level" : "Low level";

        IO.println(sLevel);

        /*
            Create an int grade (from 0 to 20). Using a ternary, create a boolean passed that is true if the grade is 11 or more. Then use that boolean in an if to print "You passed! 🎉".
         */

        int grade = 9;
        boolean passed = (grade >= 11) ? true : false;

        if (passed) {
            IO.println("You passed! 🎉");
        }

        /*
            Exercise 10: Turn the if into a ternary
            Rewrite this code using only one ternary and one println:

            boolean isHungry = true;
            if (isHungry) {
                System.out.println("Time to eat 🍕");
            }
            if (!isHungry) {
                System.out.println("Not yet");
            }
         */

        boolean isHungry = true;
        String isItTimeToEat = isHungry ? "Time to eat \uD83C\uDF55" : "Not yet";
        IO.println(isItTimeToEat);

        /* 🔴 Level 4: What does it print? */

        /*
            Work out the answer in your head first, then check it on your computer.

            Exercise 11

            int a = 10;
            int b = 20;
            if ((a > 5) && (b < 15)) {
                System.out.println("A");
            }
            if ((a > 5) || (b < 15)) {
                System.out.println("B");
            }
            if (!(a == 10)) {
                System.out.println("C");
            }
         */

        // B is printed.

        /*
            Exercise 12

            boolean isGame = false;
            int points = 100;
            String message = (!isGame && points >= 100) ? "You won" : "You lost";
            System.out.println(message);
        */

        // You won is printed.

        /*
            Exercise 13: Find the bug 🐛

            java
            int lives = 3;
            if (lives = 0) {
                System.out.println("Game over");
            }
        */

        // It should be lives == 0 because within the parenthesis should be a boolean not an assigment.

        /*
            🏆 Final challenge: Mini video game

            Create these variables:

            boolean gameOver = false;
            int score = 800;
            int levelCompleted = 5;
            int bonus = 100;
            If gameOver is false, calculate a new int finalScore = score + (levelCompleted * bonus) and print it.
            If finalScore is greater than 1000 and levelCompleted is greater than or equal to 5, print "New high score!".
            Using a ternary, create a String rank that says "Expert" if finalScore > 1200, or "Beginner" otherwise. Print it.
         */

        boolean gameOver = false;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;
        int finalScore = 0;

        if (gameOver == false) {
            finalScore = score + (levelCompleted * bonus);
            IO.println(finalScore);
        }

        if ((finalScore > 1000) && (levelCompleted >= 5)) {
            IO.println("New high score!");
        }

        String rank = (finalScore > 1200) ? "Expert" : "Beginner";
        IO.println(rank);

    }
}
