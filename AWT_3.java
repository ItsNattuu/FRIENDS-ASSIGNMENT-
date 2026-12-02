import java.awt.*;

class MyMenu extends Frame {
    MyMenu() {
        MenuBar mb = new MenuBar();
        Menu m = new Menu();
        m.add(new MenuItem("Open"));
        m.add(new MenuItem("Close"));
        m.add(new MenuItem("Save"));
        mb.add(m);
        setSize(300, 200);
        setVisible(true);

    }
}

public class AWT_3 {
    public static void main(String args[]) {
        new MyMenu();
    }
}
