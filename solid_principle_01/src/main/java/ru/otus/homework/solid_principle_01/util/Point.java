package ru.otus.homework.solid_principle_01.util;

public interface Point {

    int getCoordinateX();

    int getCoordinateY();

    void setCoordinateX(int newCoordinateX);

    void setCoordinateY(int newCoordinateY);

    Point moveTo(Vector velocity);
}
