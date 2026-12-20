package assignment1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        steam g1 =new steam();
        g1.setName("Hollow Knight");
        g1.setGenre("Metroidvania");
        g1.price = 4000;
        steam g2 = new steam("Dead cells", "Roguelike", 2000);
        System.out.print("what is your name: ");
        String userName = scanner.nextLine();
        double userBalance =scanner.nextDouble();
        user u1 = new user(userName, userBalance);
        g1.setGenre("Indie");
        order o1 = new order();
        o1.deal(u1, g2);
    }    
}
