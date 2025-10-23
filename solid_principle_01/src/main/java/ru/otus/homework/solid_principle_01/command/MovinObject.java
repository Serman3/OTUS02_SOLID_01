package ru.otus.homework.solid_principle_01.command;

import ru.otus.homework.solid_principle_01.util.Point;
import ru.otus.homework.solid_principle_01.util.Vector;

public interface MovinObject {

    Point getLocation();

    Vector getVelocity();

    void setLocation(Point newPoint);
}
