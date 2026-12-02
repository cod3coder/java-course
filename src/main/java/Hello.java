public class Hello {

    public static void main(String[] args) {
        System.out.println("Hello, Josué"); // .println() adds a blank line after printing the text.

        boolean isAlien = true;

        if (isAlien == true) {
            System.out.println("It is not an alien!");
            System.out.println("I am scared of aliens");
        }

        int topScore = 80;

        if (topScore <= 100) {
            System.out.println("You got the high score!");
        }

        int secondTopScore = 95;
        if ((topScore > secondTopScore) && (topScore < 100)) { // && and operator
            System.out.println("Greater than second score and less than 100");
        }

        if((topScore > 90) || (secondTopScore <= 90)) {
            System.out.println("Either or both of the conditions are true");
        }

        int newValue = 50;
        if (newValue == 50) { // newValue = 50 -> this code is not comparing, it's assigning the 50 to the variable, that's an int, but a boolean it's expected
            System.out.println("This is true");
        }


        boolean isCar = false;
        if (!isCar) {
            System.out.println("This is not supposed to happen");
        }

        String makeOfCar = "Volkswagen";
        boolean isDomestic = (makeOfCar == "Volkswagen") ? false : true;

        if (isDomestic) {
            System.out.println("This car is domestic to our country");
        }

        String s = (isDomestic) ? "This car is domestic" : "This car is not domestic";

        System.out.println(s);


    }

}
