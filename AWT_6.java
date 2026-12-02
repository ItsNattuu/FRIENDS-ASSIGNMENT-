import java.awt.*;

class MyMenu extends Frame {
    MyMenu() {
        MenuBar mb = new MenuBar();
        Menu m = new Menu("Edit");

        m.add(new MenuItem("Cut"));
        m.add(new MenuItem("Copy"));
        m.add(new MenuItem("Paste"));
        mb.add(m);
        setMenuBar(mb);
        setSize(300, 400);
        setVisible(true);
    }
}

public class AWT_6 {
    public static void main(String args[]) {
        new MyMenu();
    }
}
