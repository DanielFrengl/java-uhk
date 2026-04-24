package cz.uhk.fim.commands;
import cz.uhk.fim.model.GraphObject;
import java.util.List;

public class ClearAllCommand implements Command {

    private List<GraphObject> objects;
    private List<GraphObject> savedObjects;

    public ClearAllCommand(List<GraphObject> objects) {
        this.objects = objects;
    }

    @Override
    public void execute() {
        savedObjects = new java.util.ArrayList<>(objects);
        objects.clear();
    }
    @Override
    public void undo() {
        objects.addAll(savedObjects);
    }
}
