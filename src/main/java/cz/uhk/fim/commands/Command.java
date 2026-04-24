package cz.uhk.fim.commands;


public interface Command {

    void execute();
    void undo();

}
