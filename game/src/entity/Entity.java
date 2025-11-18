package entity;

public abstract class Entity {
    public int xCoord = (int) (Math.random() * World.WIDTH) + 1;
    public int yCoord = (int) (Math.random() * World.HEIGHT-2) + 2;
    public char symbol;
}
