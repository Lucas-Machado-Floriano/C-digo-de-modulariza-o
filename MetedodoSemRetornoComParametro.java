package ModulosCodigos;

import javax.swing.JOptionPane;

public class MetedodoSemRetornoComParametro {
  public static void main(String[] args) {
	  exibe("Bem vindo Lucas");
	  exibe("Bem vindo John");
	  exibe("Até mais");
      Soma(15, 20);	
}
  public static void Soma(int n1, int n2) {
	  int soma = n1 + n2;
	  exibe("A soma é "+soma);
  }
  public static void exibe (String texto) {
	  JOptionPane.showConfirmDialog(null, texto);
	  }
  }

