public class Challenge {
    public static void main(String[] args) {
        double firstVar = 20.00;
        double secondVar = 80.00;

        double firstOp = (firstVar + secondVar) * 100.00;
        // IO.println(firstOp);

        double remainder = firstOp % 40.00;
//         IO.println("Division = " + firstOp / 40.00);
//         IO.println("Modulus = " + firstOp % 40.00);

        boolean remainderIsZero = (remainder == 0) ? true : false;
        IO.println(remainderIsZero);

        if (!remainderIsZero) {
            System.out.println("got some remainder");
        }

    }
}
