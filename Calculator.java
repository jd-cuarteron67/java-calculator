import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double num1, num2, answer;
        char operation;

        System.out.println("===== BASIC CALCULATOR =====");

        System.out.print("Enter first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        operation = input.next().charAt(0);

        System.out.print("Enter second number: ");
        num2 = input.nextDouble();

        switch(operation){

            case '+':
                answer = num1 + num2;
                System.out.println("Answer = " + answer);
                break;

            case '-':
                answer = num1 - num2;
                System.out.println("Answer = " + answer);
                break;

            case '*':
                answer = num1 * num2;
                System.out.println("Answer = " + answer);
                break;

            case '/':
                if(num2 != 0){
                    answer = num1 / num2;
                    System.out.println("Answer = " + answer);
                }else{
                    System.out.println("Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid operator.");
        }

        input.close();
    }
}