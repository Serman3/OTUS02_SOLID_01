package ru.otus.homework.solid_principle_01.model.spaceShip;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.otus.homework.solid_principle_01.adapter.SpaceShipMovingAdapter;
import ru.otus.homework.solid_principle_01.model.GameItem;
import ru.otus.homework.solid_principle_01.util.Point;
import ru.otus.homework.solid_principle_01.util.PointImpl;
import ru.otus.homework.solid_principle_01.util.Vector;
import ru.otus.homework.solid_principle_01.command.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SpaceShipTest {

    private GameItem gameItem;

    private Command command;

    private MovinObject movingObject;

    private final Point location = new PointImpl(12, 5);

    private final Vector velocity = new Vector(-7, 3);

    @BeforeEach
    void setUp() {
        gameItem = new SpaceShip();
        movingObject = new SpaceShipMovingAdapter(gameItem);
        command = new Move(movingObject);
    }

    @Test
    public void moveTest() {
        gameItem.setProperty("Location", location);
        gameItem.setProperty("Velocity", velocity);

        command.execute();

        Point newLocation = movingObject.getLocation();
        assertAll(
                () -> assertEquals(newLocation.getCoordinateX(), 5),
                () -> assertEquals(newLocation.getCoordinateY(), 8)
        );
    }

    @Test
    public void moveTest_WhenCannotReadLocation_ShouldThrowException() {
        gameItem.setProperty("Velocity", velocity);

        assertThrows(RuntimeException.class, command::execute);
    }

    @Test
    public void moveTest_WhenCannotReadVelocity_ShouldThrowException() {
        gameItem.setProperty("Location", location);

        assertThrows(RuntimeException.class, command::execute);
    }

    @Test
    public void moveTest_WhenCannotSetLocation_ShouldThrowException() {
        gameItem = mock(GameItem.class);

        when(gameItem.getProperty("Location")).thenReturn(location);
        when(gameItem.getProperty("Velocity")).thenReturn(velocity);

        doThrow(new RuntimeException("Cannot set location")).when(gameItem).setProperty(eq("Location"), any(Point.class));

        movingObject = new SpaceShipMovingAdapter(gameItem);
        command = new Move(movingObject);

        assertThrows(RuntimeException.class, command::execute);
    }

}