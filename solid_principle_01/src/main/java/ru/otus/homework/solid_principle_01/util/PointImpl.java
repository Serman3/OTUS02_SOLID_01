package ru.otus.homework.solid_principle_01.util;

public class PointImpl implements Point {

    private int coordinateX;

    private int coordinateY;

    public PointImpl(int coordinateX, int coordinateY) {
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
    }

    @Override
    public int getCoordinateX() {
        return this.coordinateX;
    }

    @Override
    public int getCoordinateY() {
        return this.coordinateY;
    }

    @Override
    public void setCoordinateX(int newCoordinateX) {
        this.coordinateX = newCoordinateX;
    }

    @Override
    public void setCoordinateY(int newCoordinateY) {
        this.coordinateY = newCoordinateY;
    }

    @Override
    public Point moveTo(Vector velocity) {
        setCoordinateX(getCoordinateX() + velocity.coordinateDX());
        setCoordinateY(getCoordinateY() + velocity.coordinateDY());
        return this;
    }

}
