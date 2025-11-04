import java.awt.*;
import java.awt.event.*;

public class MyAWT extends Frame implements ActionListener {
    TextField text;
    Button butn;
    Label lb;
    MyAWT() {
        setLayout(new FlowLayout());
        lb = new Label("Enter your name:");
        text = new TextField(20);
        butn = new Button("Click Me");
        add(lb);
        add(text);
        add(butn);
        butn.addActionListener(this);
        setTitle("Krish -MyAWT");
        setSize(300, 200);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        String name = text.getText();
        System.out.println("Hello, " + name+"--- from MyAWT");
    }
    public static void main(String[] args) {
        new MyAWT();
    }
}
