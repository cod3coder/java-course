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

    }
}
