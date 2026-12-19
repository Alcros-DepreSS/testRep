package assignment_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        anime fma = new anime();
        fma.name = "fullmetal_Alchemist";
        fma.genre = "journey";
        fma.sumOfEpisodes = 64;
        System.out.println(fma.name + " " + fma.genre + " "+  fma.sumOfEpisodes);
        anime HxH = new anime("HunterxHunter","horror",150);

    }    
}
