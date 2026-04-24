package cz.uhk.fim.commands;
import cz.uhk.fim.model.GraphObject;
import java.util.List;

public class AddObjectCommand implements Command {

    private List<GraphObject> objects;
    private GraphObject objectToAdd;

    public AddObjectCommand(List<GraphObject> objects, GraphObject objectToAdd) {
        this.objects = objects;
        this.objectToAdd = objectToAdd;
    }

    @Override
    public void execute() {
        objects.add(objectToAdd);
    }
    @Override
    public void undo() {
        objects.remove(objectToAdd);
    }

}
