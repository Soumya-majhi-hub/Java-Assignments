
import java.util.Scanner;

public class GradeEvaluation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student Marks:");
        int marks = sc.nextInt();
        if(marks<0||marks>100){
            System.out.println("Invalid");
        }else if(marks>=80){
            System.out.println("A");
        }else if(marks>=60){
            System.out.println("B");
        }else if(marks>=40){
            System.out.println("C");
        }else{
            System.out.println("Fail");
        }
        sc.close();
    }
}