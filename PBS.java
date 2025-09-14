package Lab2;

import java.util.*;
public class PBS {
    public static void main(String[] args) {
        Scanner S= new Scanner(System.in);
        int price=0;
        String size="";
        while (true) {
            System.out.print("Enter pizza size (small, medium, large): ");
            size = S.nextLine();
            if (size.equals("small")) {
                price = 100;
                break;
            } else if (size.equals("medium")) {
                price = 200;
                break;
            } else if (size.equals("large")) {
                price = 300;
                break;
            } else {
                System.out.println("Invalid size! Please enter small, medium, or large.");
                continue;
            }
        }
        while (true){
            System.out.println("Do you want pepperoni (yes or NO):");
            String pepperoni=S.nextLine();
            if(pepperoni.equals("yes")) {
                if (size.equals("small")) {
                    price += 30;
                } else if (size.equals("medium")) {
                    price += 50;
                } else {
                    price += 50;
                }
                break;
            } else if (pepperoni.equals("No")) {
                break;

            }else {
                System.out.println("invalid input Enter yes or No");
                continue;
            }

        }
        while (true){
            System.out.println("Do you want chesse(Yes or No):");
            String cheese=S.nextLine();
            if(cheese.equals("yes")){
                if (size.equals("small")) {
                    price += 30;
                } else if (size.equals("medium")) {
                    price += 50;
                } else {
                    price += 80;
                }
                break;
            } else if (cheese.equals("No")) {
                break;
            }else {
                System.out.println("invalid input Answer in yes or no");
                continue;
            }
        }
        System.out.println("your Final bill is :Rs"+price);
    }
}