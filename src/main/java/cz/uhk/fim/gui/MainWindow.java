package cz.uhk.fim.gui;

import cz.uhk.fim.model.*;
import cz.uhk.fim.model.Rectangle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

import static java.awt.Color.*;

public class MainWindow extends javax.swing.JFrame {
    TriangleEditWindow winTri;
    CircleEditWindow winCirc;
    RectangleEditWindow winRect;

    JPanel controlPanel;
    JTextField tfx, tfy;
    JLabel labx, laby;
    JButton btCircle, btRectangle, btTriangle;
    JComboBox<Barva> cbBarva;
    JCheckBox xbFilled;

    private List<GraphObject> objects = new ArrayList<>();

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
        initListeners();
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

        add(controlPanel, BorderLayout.SOUTH);
        add(new MujDrawPanel(), BorderLayout.CENTER);

        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void initListeners()
    {
        btCircle.addActionListener(this::btKruhActionPerformed);
        btRectangle.addActionListener(this::btObdelnikActionPerformed);
        btTriangle.addActionListener(this::btTrojuhelnikActionPerformed);
    }

    void btTrojuhelnikActionPerformed(ActionEvent evt) {
        winTri = new TriangleEditWindow(this);
        winTri.setVisible(true);
    }

    void btKruhActionPerformed(ActionEvent evt) {
        winCirc = new CircleEditWindow(this);
        winCirc.setVisible(true);
    }

    void btObdelnikActionPerformed(ActionEvent evt) {
        winRect = new RectangleEditWindow(this);
        winRect.setVisible(true);
    }

    public void btCreateRectangleActionPerformed(ActionEvent actionEvent) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        boolean vypln = xbFilled.isSelected();
        int x =  Integer.parseInt(tfx.getText());
        int y =  Integer.parseInt(tfy.getText());
        int sirka = winRect.width();
        int vyska = winRect.height();

        winRect.setVisible(false);
        objects.add(new Rectangle(x,y,color,vypln,sirka,vyska));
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
        objects.add(new Triangle(vrcholy, color, vypln));
        repaint();
    }

    void btCreateCircleActionPerformed(ActionEvent e) {
        Color color = ((Barva) cbBarva.getSelectedItem()).color();
        boolean vypln = xbFilled.isSelected();
        int x =  Integer.parseInt(tfx.getText());
        int y =  Integer.parseInt(tfy.getText());

        winCirc.setVisible(false);
        objects.add(new Circle(x,y, color, vypln, winCirc.getR()));
        repaint();
    }

        private void initData() {
        objects.add(new Rectangle(new Point(120,100), blue,true,60,80));
        objects.add(new Circle(new Point(200,50), red,false,15));
        Point v0 = new Point(40,120);
        Point v1 = new Point(200,150);
        Point v2 = new Point(280,10);
        Point [] vrcholy  = new Point [3];
        vrcholy[0] = v0;
        vrcholy[1] = v1;
        vrcholy[2] = v2;
        objects.add(new Triangle(vrcholy, green,false));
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
            //g2d.setXORMode(Color.BLACK);
            g2d.setColor(black);
//            g2d.drawRect(3, 3, getWidth()-6, getHeight()-6);
            g2d.setStroke(new BasicStroke(2f));
            objects.forEach(o -> o.draw(g2d));
        }
    }
}
