package ru.otus.homework.solid_principle_01.adapter;

import ru.otus.homework.solid_principle_01.model.GameItem;
import ru.otus.homework.solid_principle_01.util.Point;
import ru.otus.homework.solid_principle_01.util.Vector;
import ru.otus.homework.solid_principle_01.command.MovinObject;

public class SpaceShipMovingAdapter implements MovinObject {

    private final GameItem gameItem;

    public SpaceShipMovingAdapter(GameItem gameItem) {
        this.gameItem = gameItem;
    }

    @Override
    public Point getLocation() {
        return (Point) gameItem.getProperty("Location");
    }

    @Override
    public Vector getVelocity() {
        return (Vector) gameItem.getProperty("Velocity");
    }

    @Override
    public void setLocation(Point newPoint) {
        gameItem.setProperty("Location", newPoint);
    }
}
