package view;

import controller.RedesController;
import javax.swing.JOptionPane;

public class Main {

	public static void main(String[] args) {
		int opc = 0;
		RedesController rc = new RedesController();

		while (opc != 3) {
			opc = Integer.parseInt(
					JOptionPane.showInputDialog("Digite a opção: \n1- Método IP \n2- Método Ping \n3 - Sair"));
			switch (opc) {
			case 1:
				rc.ip();
				break;
			case 2:
				rc.ping();
				break;
			case 3:
				System.exit(0);
				break;
			default:
				JOptionPane.showMessageDialog(null, "Inválida");
				break;
			}
		}
	}

}
