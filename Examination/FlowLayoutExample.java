import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FlowLayoutExample extends JFrame {

    JLabel l1;
    JLabel l2;
    JTextField t1;
    JTextField t2;
    JButton b1, b2, b3;
    int count = 0;

    public FlowLayoutExample() {
        setLayout(new FlowLayout());

        l1 = new JLabel("Counter");
        add(l1);

        t1 = new JTextField(count + "", 10);
        t1.setEditable(false);
        add(t1);

        b1 = new JButton("Up");
        b2 = new JButton("Down");
        b3 = new JButton("Reset");

        add(b1);
        add(b2);
        add(b3);

        // Button Actions
        b1.addActionListener(e -> {
            count++;
            t1.setText(count + "");
        });

        b2.addActionListener(e -> {
            count--;
            t1.setText(count + "");
        });

        b3.addActionListener(e -> {
            count = 0;
            t1.setText(count + "");
        });

        setSize(400, 100);
        setTitle("Swing Counter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FlowLayoutExample();
    }
}
