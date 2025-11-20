public class Exercise {
    public static void main(String[] args){

    // --- Smart Console Calculator ----

    //Step 1: Initialize the variable
    double num1 = 100;
    double num2 = 20;
    char operator = '/';
    String again = "y";

    //Step 2: Use while loop to control execution

    while (again.equals("y")) {

    //Step 3: Perform arithmetic operation
        if (operator == '+') {
        System.out.println("Result: " + (num1 + num2));
        } else if (operator == '-') {
        System.out.println("Result: " + (num1 - num2));
        } else if (operator == '*') {
        System.out.println("Result: " + (num1 * num2));
        } else if (operator == '/') {
              if (num2 == 0) {
            System.out.println("Cannot divide by zero.");
            } else {
                System.out.println("Result: " + (num1 / num2));
            }
        } else { 
            System.out.println("Invalid operator.");

        }

        // Step 4: Stop loop after first run

        again = "n";

    }
    
    // Step 5: Print closing message
    System.out.println("Thank you for using the calculator.");
        

    }
}