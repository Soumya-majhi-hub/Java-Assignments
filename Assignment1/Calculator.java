import java.util.Scanner;
public class Calculator{
    public static void main(String[]argv){
        Scanner sc = new Scanner(System.in);

        System.out.println("First Number");
        double num1=sc.nextDouble();
        System.out.println("Second Number");
        double num2=sc.nextDouble();

        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Divide");

        System.out.println("Enter Choice");
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println(num1+num2);
                break;
            case 2:
                System.out.println(num1-num2);
                break;
            case 3:
                System.out.println(num1*num2);
                break;
            case 4:
                if(num2!=0){
                    System.out.println(num1/num2);
                }else{
                    System.out.println("Cannot Divide");
                }
                break;
            default:
                System.out.println("Invalid Choice");
        }
        sc.close();
    }

}