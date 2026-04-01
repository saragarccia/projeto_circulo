package principal;

import javax.swing.JOptionPane;
import model.Circulo;

public class Principal {

    public static void main(String[] args) {

        Circulo cir1 = new Circulo();

        cir1.setRaio(Double.parseDouble(JOptionPane.showInputDialog("Digite o raio do círculo")));

        JOptionPane.showMessageDialog(null, "A área do círculo é " + cir1.getArea());
    }
}
