
import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {

        double salario;
        int dependentes;

        // Vetores usados como parâmetros por referência
        double[] novoSalario = new double[1];
        double[] percentual = new double[1];

        salario = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o salário do funcionário:")
        );

        dependentes = Integer.parseInt(
                JOptionPane.showInputDialog("Digite a quantidade de dependentes:")
        );

        // Chamada da sub-rotina
        reajuste(salario, dependentes, novoSalario, percentual);

        // Exibição no programa principal
        JOptionPane.showMessageDialog(
                null,
                "Salário antigo: R$ " + String.format("%.2f", salario)
                + "\nPercentual aplicado: " + percentual[0] + "%"
                + "\nNovo salário: R$ " + String.format("%.2f", novoSalario[0])
        );
    }

    // Sub-rotina tipo procedimento
    static void reajuste(double salario, int dependentes,
            double[] novoSalario, double[] percentual) {

        // 25,5%
        if (salario < 2000 && dependentes > 2) {

            percentual[0] = 25.5;

        } // 15%
        else if (salario >= 2000 && dependentes >= 1) {

            percentual[0] = 15;

        } // 7,5%
        else if (salario > 3000 && dependentes == 0) {

            percentual[0] = 7.5;

        } // Sem reajuste
        else {

            percentual[0] = 0;

        }

        // Calcula novo salário
        novoSalario[0] = salario + (salario * percentual[0] / 100);
    }
}
