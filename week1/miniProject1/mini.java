
import java.util.Scanner;

public class mini{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000.0;
        
        while(true){
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Exit");

            System.out.println("Enter Choice:");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Available Balance:"+balance);
                    break;
                case 2:
                    System.out.println("Amount you want to deposit:");
                    double deposit=sc.nextDouble();
                    if(deposit>0){
                        balance+=deposit;
                        System.out.println("Balance:"+balance);
                    }else{
                        System.out.println("Invalid Amount");
                    }
                    break;
                case 3:
                    System.out.println("Amount you want to withdraw:");
                    double withdraw=sc.nextDouble();
                    if(withdraw>=0&&withdraw<balance){
                        balance-=withdraw;
                        System.out.println("Balance:"+balance);
                    }else{
                        System.out.println("Invalid Amount");
                    }
                    break;
                case 4:
                    System.out.println("Thank You For Visiting");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}