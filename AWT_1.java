import java.awt.*;
import java.awt.event.*;

class Hello extends Frame implements MouseListener {
    Hello()// yeh constructor hota hai dallo
    {
        addMouseListener(this);
        setSize(300, 300);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        setTitle("Hello");
    }

    public void mousePressed(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }
}

public class AWT_1 {
    public static void main(String args[]) {
        new Hello();
    }
}
// isko ekbaar run karna , ek white blank page khulega like UI type shit
// usmai click karoge toh file ka naam HELLO ayega isse simpler code i cant
// write sorry
// yeh likho tabtak baaki files likhke bhej rhi