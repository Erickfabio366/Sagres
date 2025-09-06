package visao;

import javax.swing.JFrame;

public class Frame extends JFrame
{
	public Frame()
	{
		super("Sistema Gestão Escolar");
		this.setVisible(true);
		this.setSize(800, 600);
		this.setResizable(false);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
	}
}
