package ru.otus.homework.solid_principle_01.adapter;

import ru.otus.homework.solid_principle_01.model.GameItem;
import ru.otus.homework.solid_principle_01.command.RotatingObject;

public class SpaceShipRotatingAdapter implements RotatingObject {

    private final GameItem gameItem;

    public SpaceShipRotatingAdapter(GameItem gameItem) {
        this.gameItem = gameItem;
    }

    @Override
    public int getDirection() {
        return (int) gameItem.getProperty("Direction");
    }

    @Override
    public void setDirection(int newDirection) {
        gameItem.setProperty("Direction", newDirection);
    }

    @Override
    public int getAngularVelocity() {
        return (int) gameItem.getProperty("AngularVelocity");
    }

    @Override
    public int getDirectionsNumber() {
        return (int) gameItem.getProperty("DirectionsNumber");
    }
}
