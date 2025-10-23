package ru.otus.homework.solid_principle_01.command;

public interface RotatingObject {

    int getDirection();

    void setDirection(int newDirection);

    int getAngularVelocity();

    int getDirectionsNumber();

}
