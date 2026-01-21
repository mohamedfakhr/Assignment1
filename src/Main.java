import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numm1 = 25 , numm2 = 10 ;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter First Number");
        int num1 = scanner.nextInt();
        System.out.println("Enter Second Number");
        int num2 = scanner.nextInt();
//        int sum = num1 + num2 , dif = num2-num1 ;
        System.out.println("Print the sum of the two numbers" +" "+ (num1+num2));

        System.out.println("Print the difference between them"+" "+ (num1-num2));
        System.out.println("Print the product"+" "+ (num1*num2));
        System.out.println("Print the remainder "+" "+ (num1%num2));

        if (num2>num1) {
          System.out.println("The largest number" + num2);
        }
       else {
            System.out.println("The largest number" + num1);
        }

        if (num2 == num1) {
            System.out.println("two numbers are equal ");
        }
        else {
            System.out.println("two numbers are not equal " );
        }
        if (num2 >0 && num1 > 0) {
            System.out.println("Both are positive ");
        }
        else if ((num1 > 0 && num2 <= 0) || (num1 <= 0 && num2 > 0)) {
            System.out.println("One is positive");
        }
        else {
                System.out.println("No positives");

            }

        String greater = (num1>num2)? "num1 is greater" : "num2 is greater";
         System.out.println(greater);
        String result = (num1 % 2 ==0 ) ? "num1 is even" : "num1 is odd ";
        System.out.println(result);
        scanner.close();
    }

    }
