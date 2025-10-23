package ru.otus.homework.solid_principle_01.command;

public class Rotate implements Command {

    private final RotatingObject rotatingObject;

    public Rotate(RotatingObject rotatingObject) {
        this.rotatingObject = rotatingObject;
    }

    @Override
    public void execute() {
        rotatingObject.setDirection(
                (rotatingObject.getDirection() + rotatingObject.getAngularVelocity()) % rotatingObject.getDirectionsNumber()
        );
    }
}
