package visao;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PanelCadastroAluno extends JPanel
{
	private JLabel lblNome;
	private JLabel lblEmail;
	private JTextField txtNome;
	private JTextField txtEmail;
	
	public PanelCadastroAluno()
	{
		super();
		this.add(getLblNome());
		this.add(getLblEmail());
		this.add(getTxtNome());
		this.add(getTxtEmail());
	}
	
	public JLabel getLblNome()
	{
		if(lblNome == null)
		{
			lblNome = new JLabel();
			lblNome.setText("Nome:");
		}
		return lblNome;
	}
	
	public JLabel getLblEmail()
	{
		if(lblEmail == null)
		{
			lblEmail = new JLabel();
			lblEmail.setText("E-mail:");
		}
		return lblEmail;
	}
	
	public JTextField getTxtNome()
	{
		if(txtNome == null)
		{
			txtNome = new JTextField();
		}
		return txtNome;
	}
	
	public JTextField getTxtEmail()
	{
		if(txtEmail == null)
		{
			txtEmail = new JTextField();
		}
		return txtEmail;
	}
}
