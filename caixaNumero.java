package exercicios;

import javax.swing.JOptionPane;

public class caixaNumero {
    public static void main(String[] args) {
        
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade"));

        JOptionPane.showMessageDialog(null, "Sua idade é: " + idade);
    }
    
}
