package cz.uhk.fim.commands;
import cz.uhk.fim.model.GraphObject;
import java.util.List;

public class DeleteObjectCommand implements Command {
    private List<GraphObject> objects;
    private GraphObject objectToDelete;

    public DeleteObjectCommand(List<GraphObject> objects, GraphObject objectToDelete) {
        this.objects = objects;
        this.objectToDelete = objectToDelete;
    }

    @Override
    public void execute() {
        objects.remove(objectToDelete);
    }
    @Override
    public void undo() {
        objects.add(objectToDelete);
    }
}
