package cz.uhk.fim.gui;

import cz.uhk.fim.commands.ClearAllCommand;
import cz.uhk.fim.commands.DeleteObjectCommand;
import cz.uhk.fim.model.GraphObject;

import javax.swing.*;
import java.awt.*;

public class EraseWindow extends JFrame {

    MainWindow mainWindow;

    JButton btVymazat, btVymazatVse;
    JPanel objectPanel;
    JList list;
    JScrollPane scList;

    public EraseWindow(MainWindow mainWindow) {
        super("Vyber objekty k smazani");
        this.mainWindow = mainWindow;
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setSize(500, 200);
        initGui();
    }

    public void refreshList() {
        list.setListData(mainWindow.getObjects().toArray());
    }



    private void initGui() {
        objectPanel = new JPanel();
        objectPanel.setLayout(new FlowLayout());
        list = new JList();
        list.setModel(new DefaultListModel());
        list.setListData(mainWindow.getObjects().toArray());

        scList = new JScrollPane(list);
        scList.setSize(60, 600);
        objectPanel.add(scList);
        add(objectPanel, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        btVymazat = new JButton("Vymazat");
        btVymazatVse = new JButton("Vymazat vse");
        buttonPanel.add(btVymazat);
        buttonPanel.add(btVymazatVse);
        add(buttonPanel, BorderLayout.SOUTH);


        btVymazat.addActionListener(e -> {
            Object selected = list.getSelectedValue();
            if (selected instanceof GraphObject) {
                mainWindow.getUndoManager().executeCommand(new DeleteObjectCommand(mainWindow.getObjects(), (GraphObject) selected));
                mainWindow.list.setListData(mainWindow.getObjects().toArray());
                mainWindow.refreshActionList();
                mainWindow.repaint();
                refreshList();
            }
        });

        btVymazatVse.addActionListener(e -> {
            mainWindow.getUndoManager().executeCommand(new ClearAllCommand(mainWindow.getObjects()));
            mainWindow.list.setListData(mainWindow.getObjects().toArray());
            mainWindow.refreshActionList();
            mainWindow.repaint();
            refreshList();
        });
    }
}
