package actions;

import model.Club;

public interface Actable {
    //actions.Actable interface is applied to classes at endpoints of the UI tree
    //actions.Actable classes are called via the UI element it belongs to.
    public default void act(Club club){};
}
//wario &

