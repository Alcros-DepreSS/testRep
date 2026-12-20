package assignment1;

import java.util.Scanner;

public class order {
    public void deal(user u,steam g){
        Scanner scanner = new Scanner(System.in);
        int gameid = scanner.nextInt();
        int price =0;
        if(g.id ==gameid){
            price = g.price;
        if (price > u.balance){
        u.balance = u.balance - price;
        System.out.println("you bouth" + g.name + "now you have " + u.balance);}
    }
}
}
