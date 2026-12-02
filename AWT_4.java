import java.awt.*;

class Calculator extends Frame {
    Calculator() {
        setLayout(new GridLayout(4, 4));

        String s = "789/456*123-0.=+";

        for (int i = 0; i < s.length(); i++)
            add(new Button("" + s.charAt(i)));

        setSize(250, 250);
        setVisible(true);
    }
}

public class AWT_4 {
    public static void main(String[] args) {
        new Calculator();
    }
}
