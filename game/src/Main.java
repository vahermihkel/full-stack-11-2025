import entity.Enemy;
import entity.Entity;
import entity.Player;
import entity.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.printf("Hello and welcome!");

//        int t2isarvulineMuutuja = 3; // kuni 2.1miljardit
//        double komakohagaMuutuja = 0.923; // 15 komakohaga arv
//        boolean kahendV22rtus = true;
//        String s6nalineV22rtus = "Sõna";
//
//        char t2ht = 'a';
//        long suuremKui2Miljardit = 41232412321L;
//        float m2lukohtaKokkuhoidevKomakoht = 3.1F;
//        short kuni3200 = 32000;
//        byte kuni127 = 127;


        Player p1 = new Player();
        Enemy enemy = new Enemy();

        List<Entity> entities = new ArrayList<>();
        entities.add(enemy);
        entities.add(p1);

        Scanner scanner = new Scanner(System.in);

        World.drawMap(entities);
        String input = scanner.nextLine();

        while (!input.equals("exit")) {
            p1.move(input);
            World.drawMap(entities);
            input =  scanner.nextLine();
        }
    }


}
