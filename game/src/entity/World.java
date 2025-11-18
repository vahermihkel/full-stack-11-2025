package entity;

import java.util.List;

public class World {
    public static int WIDTH = 10;
    public static int HEIGHT = 6;

    public static void drawMap(List<Entity> entities) {

        for (int y = 1; y <= World.HEIGHT; y++) {
            System.out.print("|");
            for (int x = 1; x <= World.WIDTH; x++) {
                if (y == 1 || y == World.HEIGHT) {
                    System.out.print("-");
                } else {
                    char symbol = ' ';
                    for (Entity e : entities) {
                        if (x == e.xCoord && y == e.yCoord) {
                            symbol = e.symbol;
                        }
                    }
                    System.out.print(symbol);
//                    if (x == player.xCoord && y == player.yCoord) {
//                        System.out.print(player.symbol + "");
//                    } else if (x == enemy.xCoord && y == enemy.yCoord) {
//                        System.out.print(enemy.symbol + "");
//                    } else {
//                        System.out.print(" ");
//                    }
                }
            }
            System.out.println("|");
        }
    }
}
