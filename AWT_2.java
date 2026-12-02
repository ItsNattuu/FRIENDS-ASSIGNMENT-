import java.awt.*;

class MyFrame extends Frame {
    MyFrame() {
        setLayout(new FlowLayout());
        add(new Label("Name:"));
        add(new TextField(37));
        add(new Checkbox("Java"));
        add(new Checkbox("Python"));
        setSize(300, 400);
        setVisible(true);
    }
}

public class AWT_2 {
    public static void main(String args[]) {
        new MyFrame();
    }
}
// iska output mai ek white page khulega jismai name likha hoga and ek checklist
// hoga
// java and python mai choose karne mai
// aur yeh textfield basically size of the textbox type shit hai kuch utna yaad
// nhi chatgpt karlena