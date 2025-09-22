public class ArithmeticOperations {
    public static void main(String[] args) {
        int intOperandA = 15;
        int intOperandB = 20;
        int intSum;
        int intProduct;
        int intDifference;
        int intQuotient;
        int intModulo;

        double doubleOperandA = 3.50;
        double doubleOperandB = 4.50;
        double doubleSum;
        double doubleProduct;
        double doubleDifference;
        double doubleQuotient;

        // Integer operations
        intSum = intOperandA + intOperandB;
        intProduct = intOperandA * intOperandB;
        intDifference = intOperandA - intOperandB;
        intQuotient = intOperandB / intOperandA;  // integer division (truncates decimals)
        intModulo = intOperandB % intOperandA;    // remainder

        // Double operations
        doubleSum = doubleOperandA + doubleOperandB;
        doubleProduct = doubleOperandA * doubleOperandB;
        doubleDifference = doubleOperandA - doubleOperandB;
        doubleQuotient = doubleOperandB / doubleOperandA;  // keeps decimal precision

        // Output for integers
        System.out.println(intOperandA + " + " + intOperandB + " = " + intSum);
        System.out.println(intOperandA + " * " + intOperandB + " = " + intProduct);
        System.out.println(intOperandA + " - " + intOperandB + " = " + intDifference);
        System.out.println(intOperandB + " / " + intOperandA + " = " + intQuotient);
        System.out.println(intOperandB + " % " + intOperandA + " = " + intModulo);

        // Output for doubles
        System.out.println(doubleOperandA + " + " + doubleOperandB + " = " + doubleSum);
        System.out.println(doubleOperandA + " * " + doubleOperandB + " = " + doubleProduct);
        System.out.println(doubleOperandA + " - " + doubleOperandB + " = " + doubleDifference);
        System.out.println(doubleOperandB + " / " + doubleOperandA + " = " + doubleQuotient);
    }
}