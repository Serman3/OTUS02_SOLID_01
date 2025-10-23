package ru.otus.homework.solid_principle_01.command;

public class Move implements Command {

    private final MovinObject movinObject;

    public Move(MovinObject movinObject) {
        this.movinObject = movinObject;
    }

    @Override
    public void execute() {
        movinObject.setLocation(
                movinObject.getLocation().moveTo(movinObject.getVelocity())
        );
    }
}
