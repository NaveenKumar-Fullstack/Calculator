import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args){
        Calculator calculator = new Calculator();
        Scanner sc = new Scanner(System.in);

         boolean flag = true;
        do{
            System.out.println("Calculator Menu :");
            System.out.println("1 -> Addition.");
            System.out.println("2 -> Subtraction.");
            System.out.println("3 -> Multiplication.");
            System.out.println("4 -> Division.");
            System.out.println("5 -> Exit.");

            System.out.println("Select an operation ( 1 - 5 ): ");
            int choice = sc.nextInt();

            double number1=0;
            double number2=0;
            if(choice > 0 && choice < 5 ){
                System.out.println("Enter First Number");
                number1 = sc.nextDouble();
                System.out.println("Enter Second Number");
                number2 = sc.nextDouble();

            };

            switch (choice){

                case 1 :
                    double add = calculator.Addition(number1,number2);
                    System.out.println("Result of Addition : "+add);
                    break;
                case 2 :
                    double sub = calculator.Subtraction(number1,number2);
                    System.out.println("Result of Subtraction : "+sub);
                    break;
                case 3 :
                    double mul = calculator.Multiplication(number1,number2);
                    System.out.println("Result of Multiplication : "+mul);
                    break;
                case 4 :

                    if(number2 != 0){
                        double div = calculator.Division(number1,number2);
                        System.out.println("Result of Division : "+div);
                    }else {
                        System.out.println("Cannot divide by zero");

                    }

                    break;


                case 5 :

                    System.out.println("Thank you for using Calculator ! ");
                    break;
                default:
                    System.out.println("Wrong option");

            }
            if(choice >= 5 || choice < 1){
                flag = false;
                break;
            }

        }while (flag);
    }
}
