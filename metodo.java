package exercicios;

import java.util.function.IntUnaryOperator;

import javax.swing.JOptionPane;

public class metodo {
    public static void main(String[] args) {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Numero 1: "));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Numero 2: "));
        
        int op = Integer.parseInt(JOptionPane.showInputDialog(
            "1 +\n2 -\n3 * \n4 /"
        ));

        double resultado = calculadora.calcular (n1, n2, op);
        JOptionPane.showConfirmDialog(null, "Resultado: " + resultado);

    }
    
}
