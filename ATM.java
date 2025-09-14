package Lab2;

import java.util.Scanner;

public class ATM {
    private static final int PIN=1234;
    private static double balance=0;
    public static int count=0;

    public static void main(String[] args) {
        Scanner S=new Scanner(System.in);

        System.out.println("Welcome To SS Banking");
        System.out.println("Enter PIN to login");

        while (true) {

           int  pin = S.nextInt();

           if (pin==PIN){
               System.out.println("Welcome To SS Banking");
               while (true){
                   System.out.println("1)Deposit");
                   System.out.println("2)Withdraw");
                   System.out.println("3)Check Balance");
                   System.out.println("4)Exit");

                   int choice=S.nextInt();
                   switch (choice){
                       case 1:
                           System.out.println("Enter Amount to Deposite");
                           double deposite=S.nextDouble();
                           balance +=deposite;

                       case 2:
                           System.out.println("Enter Amount to Withdraw");
                   }
               }


           } else {
               count ++;
           }
           if (count==3) {
               System.out.println("Account Locked!Please Visit Bank Brank");
               break;
           }
           else {
               System.out.println("Wrong PIN Try Again! Attempt Left "+(3-count));
           }

        }
    }
}
