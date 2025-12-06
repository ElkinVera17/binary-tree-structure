package ejecutable;

import gui.GUIArboles;
import javax.swing.SwingUtilities;

public class Principal {

	public static void main(String[] args) {
       
        SwingUtilities.invokeLater(() -> {
            GUIArboles gui = new GUIArboles();
            gui.setVisible(true);
        });
    }
}