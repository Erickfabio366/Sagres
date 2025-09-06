package controle;

import visao.Frame;
import visao.PanelCadastroAluno;

public class ControladorFrame
{
	public static void main(String[] args)
	{
		Frame frame = new Frame();
		PanelCadastroAluno panelCadastroAluno = new PanelCadastroAluno();
		frame.setContentPane(panelCadastroAluno);
		frame.repaint();
		frame.validate();
	}
}
