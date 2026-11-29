
import javax.swing.JOptionPane;

import biblioteca.Biblioteca;
import gui.GuiLoader;

public class Turing {

    public static void main(String[] args) {

        try {
            Biblioteca biblioteca = new Biblioteca();
            GuiLoader loader = new GuiLoader(biblioteca);
            loader.load();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocorreu um erro grave no sistema!", "ERRO!", JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
            System.exit(0);
        }
    }
}
