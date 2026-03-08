//import Lang.java.System;
import java.util.Scanner;
public class rsown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int itemquantity = sc.nextInt();
        sc.nextLine();
        int rent_per_item_per_day = sc.nextInt();
        sc.nextLine();
        int no_of_days = sc.nextInt();
        sc.nextLine();
        int damaged_items = sc.nextInt();
        sc.nextLine();
        int damage_charge_per_item = sc.nextInt();
        sc.nextLine();
        int advance_amount = sc.nextInt();
        sc.close();
        int total_rent = itemquantity * rent_per_item_per_day * no_of_days;
        int damage_cost = damaged_items * damage_charge_per_item; 
        int final_amount = total_rent + damage_cost;
        int balance = final_amount - advance_amount;
        System.out.println("total rent is " + total_rent);
        System.out.println("damage cost is " + damage_cost);
        System.out.println("final amount is " + final_amount);
        System.out.println("balance is " + balance);
    }
}

