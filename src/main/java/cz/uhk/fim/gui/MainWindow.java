package cz.uhk.fim.gui;

import cz.uhk.fim.commands.AddObjectCommand;
import cz.uhk.fim.commands.ClearAllCommand;
import cz.uhk.fim.commands.DeleteObjectCommand;
import cz.uhk.fim.model.*;
import cz.uhk.fim.model.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import static java.awt.Color.*;

public class MainWindow extends javax.swing.JFrame {
    TriangleEditWindow winTri;
    CircleEditWindow winCirc;
    RectangleEditWindow winRect;
    LineEditWindow winLine;
    EraseWindow winEra;

    MujDrawPanel drawPanel;
    JPanel controlPanel, objectPanel, actionPanel;
    JTextField tfx, tfy;
    JLabel labx, laby;
    JList list, actionList;
    JScrollPane scList, scActionList;
    JButton btCircle, btRectangle, btTriangle, btLine, btUndo, btRedo;
    JComboBox<Barva> cbBarva;
    JCheckBox xbFilled, xbEraser;

    private List<GraphObject> objects = new ArrayList<>();
    private List<GraphObject> selectedObjects = new ArrayList<>();

    public UndoManager getUndoManager() {
        return undoManager;
    }

    public List<GraphObject> getObjects() {
        return objects;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainWindow().setVisible(true);
            }
        });
    }



    public MainWindow() {
        super("Grafika");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initGui();
        initData();
        initWindows();
        initListeners();

    }

    private UndoManager undoManager = new UndoManager();

    private void initWindows() {
        winTri = new TriangleEditWindow(this);
        winCirc = new CircleEditWindow(this);
        winRect = new RectangleEditWindow(this);
        winLine = new LineEditWindow(this);
        winEra = new EraseWindow(this);
        winTri.setVisible(false);
        winCirc.setVisible(false);
        winRect.setVisible(false);
        winLine.setVisible(false);
        winEra.setVisible(false);
    }

    private void initGui()
    {
        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        labx = new JLabel("x");
        controlPanel.add(labx);
        tfx = new JTextField("", 8);
        controlPanel.add(tfx);
        laby = new JLabel("y");
        controlPanel.add(laby);
        tfy = new JTextField("", 8);
        controlPanel.add(tfy);

        xbFilled = new JCheckBox("vypln", false);
        controlPanel.add(xbFilled);

        cbBarva = new JComboBox<>(Barva.values());
        controlPanel.add(cbBarva);

        btCircle = new JButton("Circle");
        controlPanel.add(btCircle);
        btRectangle = new JButton("Rectangle");
        controlPanel.add(btRectangle);
        btTriangle = new JButton("Triangle");
        controlPanel.add(btTriangle);
        btLine = new JButton("Line");
        controlPanel.add(btLine);
        xbEraser = new JCheckBox("Eraser", false);
        controlPanel.add(xbEraser);

        btUndo = new JButton("Undo");
        controlPanel.add(btUndo);
        btRedo = new JButton("Redo");
        controlPanel.add(btRedo);

        add(controlPanel, BorderLayout.SOUTH);

        objectPanel = new JPanel();
        objectPanel.setLayout(new FlowLayout());
        list = new JList();
        list.setModel(new DefaultListModel());
        list.setListData(objects.toArray());

        scList = new JScrollPane(list);
        scList.setSize(60, 600);
        objectPanel.add(scList);
        add(objectPanel, BorderLayout.EAST);

        actionPanel = new JPanel();
        actionPanel.setLayout(new BorderLayout());
        actionPanel.setBorder(BorderFactory.createTitledBorder("Actions"));
        actionList = new JList();
        actionList.setModel(new DefaultListModel());
        scActionList = new JScrollPane(actionList);
        actionPanel.add(scActionList, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.WEST);

        drawPanel = new MujDrawPanel();
        drawPanel.setFocusable(true);
        add(drawPanel, BorderLayout.CENTER);

        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void initListeners() {
        btCircle.addActionListener(this::btKruhActionPerformed);
        btRectangle.addActionListener(this::btObdelnikActionPerformed);
        btTriangle.addActionListener(this::btTrojuhelnikActionPerformed);
        btLine.addActionListener(this::btLineActionPerformed);

        CustomMouseListener mouseListener = new CustomMouseListener();
        drawPanel.addMouseListener(mouseListener);
        drawPanel.addMouseMotionListener(mouseListener);
    
        xbEraser.addActionListener(e -> {
            if (xbEraser.isSelected()) {
                winEra.refreshList();
                winEra.setVisible(true);
            }
        });

        btUndo.addActionListener(e -> {
            undoManager.undo();
            list.setListData(objects.toArray());
            refreshActionList();
            repaint();
        });

        btRedo.addActionListener(e -> {
            undoManager.redo();
            list.setListData(objects.toArray());
            refreshActionList();
            repaint();
        });

        int menuShortcutMask = Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx();

        drawPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Z, menuShortcutMask), "undo");
        drawPanel.getActionMap().put("undo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                undoManager.undo();
                list.setListData(objects.toArray());
                refreshActionList();
                repaint();
            }
        });

        drawPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Y, menuShortcutMask), "redo");
        drawPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_Z, menuShortcutMask | InputEvent.SHIFT_DOWN_MASK), "redo");
        drawPanel.getActionMap().put("redo", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                undoManager.redo();
                list.setListData(objects.toArray());
                refreshActionList();
                repaint();
            }
        });

    }

    private class CustomMouseListener extends MouseAdapter {
        GraphObject object = null;

        public void mouseClicked(MouseEvent e) {
            tfx.setText(String.valueOf(e.getX()));
            tfy.setText(String.valueOf(e.getY()));
        }

        public void mousePressed(MouseEvent e) {
            int px = e.getX();
            int py = e.getY();
            for (GraphObject o : objects) {
                if (o.over(px, py))
                    selectedObjects.add(o);
            }
            list.setListData(selectedObjects.toArray());
            int index = selectedObjects.size() - 1;
            if (index >= 0) {
                list.setSelectedIndex(index);
                object = selectedObjects.get(index);
            }
        }

        public void mouseDragged(MouseEvent e) {
            if (object != null) {
                int px = e.getX();
                int py = e.getY();

                int w = drawPanel.getWidth();
                int h = drawPanel.getHeight();
                if (0 < px && px < w && 0 < py && py < h)
                    object.move(px, py);
                repaint();
            }
        }

        public void mouseReleased(MouseEvent e) {
            selectedObjects.clear();
            list.setListData(selectedObjects.toArray());
            object = null;
            repaint();
        }

        public void mouseMoved(MouseEvent e) {
        }

        public void mouseEntered(MouseEvent e) {
        }

        public void mouseExited(MouseEvent e) {
        }
    }

    void btTrojuhelnikActionPerformed(ActionEvent evt) {
        winTri.setVisible(true);
    }

    void btKruhActionPerformed(ActionEvent evt) {
        winCirc.setVisible(true);
    }

    void btObdelnikActionPerformed(ActionEvent evt) {
        winRect.setVisible(true);
    }

    void btLineActionPerformed(ActionEvent evt) {
        winLine.setVisible(true);
    }

    public void btCreateRectangleActionPerformed(ActionEvent actionEvent) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        boolean vypln = xbFilled.isSelected();
        int x =  Integer.parseInt(tfx.getText());
        int y =  Integer.parseInt(tfy.getText());
        int sirka = winRect.width();
        int vyska = winRect.height();

        winRect.setVisible(false);
        undoManager.executeCommand(new AddObjectCommand(objects, new Rectangle(vyska, sirka, color, vypln, x, y)));
        list.setListData(objects.toArray());
        refreshActionList();
        repaint();
    }

    void btCreateTriangleActionPerformed(ActionEvent e) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        boolean vypln = xbFilled.isSelected();

        Point [] vrcholy = new Point[3];
        int x [] = winTri.xcoord();
        int y [] = winTri.ycoord();

        for (int i = 0; i < 3; i++) {
            vrcholy[i] = new Point(x[i], y[i]);
        }

        winTri.setVisible(false);
        undoManager.executeCommand(new AddObjectCommand(objects, new Triangle(vrcholy, color, vypln)));
        list.setListData(objects.toArray());
        refreshActionList();
        repaint();
    }

    void btCreateCircleActionPerformed(ActionEvent e) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        boolean vypln = xbFilled.isSelected();
        int x =  Integer.parseInt(tfx.getText());
        int y =  Integer.parseInt(tfy.getText());

        winCirc.setVisible(false);
        undoManager.executeCommand(new AddObjectCommand(objects, new Circle(x,y, color, vypln, winCirc.getR())));
        list.setListData(objects.toArray());
        refreshActionList();
        repaint();
    }

    public void btCreateLineActionPerformed(ActionEvent e) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        int x = Integer.parseInt(tfx.getText());
        int y = Integer.parseInt(tfy.getText());
        int endX = winLine.getEndX();
        int endY = winLine.getEndY();
        int width = winLine.getLineWidth();

        winLine.setVisible(false);
        undoManager.executeCommand(new AddObjectCommand(objects, new Line(new Point(x, y), new Point(endX, endY), color, width)));
        list.setListData(objects.toArray());
        refreshActionList();
        repaint();
    }

        public void refreshActionList() {
            DefaultListModel model = (DefaultListModel) actionList.getModel();
            model.clear();
            for (cz.uhk.fim.commands.Command c : undoManager.getUndoStack()) {
                model.addElement(c.getClass().getSimpleName() + " (Undoable)");
            }
            for (int i = undoManager.getRedoStack().size() - 1; i >= 0; i--) {
                model.addElement(undoManager.getRedoStack().get(i).getClass().getSimpleName() + " (Redoable)");
            }
        }

        private void initData() {

    }

    class MujDrawPanel extends JPanel {
        public MujDrawPanel() {
            setLayout(null);
        }



        @Override
        public void paint(Graphics g) {
            super.paint(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setColor(Color.white);
            g2d.fillRect(0, 0, getWidth(), getHeight());
            g2d.setStroke(new BasicStroke(6f));
            g2d.setColor(black);
            g2d.setStroke(new BasicStroke(2f));
            objects.forEach(o -> o.draw(g2d));
        }
    }
}
