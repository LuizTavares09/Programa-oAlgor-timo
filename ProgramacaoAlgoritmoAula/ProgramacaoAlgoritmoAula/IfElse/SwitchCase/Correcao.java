package IfElse.SwitchCase;

import javax.swing.JOptionPane;

public class Correcao {
    public static void main(String[] args) {

        double total;
        
        double consumo = Double.parseDouble(JOptionPane.showInputDialog("Digite o consumo em KWH"));
        int bandeira = Integer.parseInt(JOptionPane.showInputDialog("Digite a bandeira tarifária:\n1 -Verde \n2 - Amarelo\n3 - Vermelha"));

        switch (bandeira) {
            case 1:
            total = consumo * 0.5;    
            JOptionPane.showMessageDialog(null,"O valor total da conta é " + total);
 
                break;
                case 2:
             total = consumo * 0.5 * 1.1;
             JOptionPane.showMessageDialog(null,"O valor total da conta é " + total);
        
             break;
             case 3:
             total = consumo * 0.5 * 1.25;
             JOptionPane.showMessageDialog(null,"O valor total da conta é " + total);
            default:
            JOptionPane.showMessageDialog(null,"Bandeira tarifária inválida");
                break;
        }

    }
}
