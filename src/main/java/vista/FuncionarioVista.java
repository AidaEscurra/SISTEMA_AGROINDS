package vista;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;

import componentes.JDialogGenerico;
import componentes.JLabelGenerico;
import componentes.JtextFieldGenerico;
import controlador.FuncionarioController;
import modelo.PersonaModelo;

public class FuncionarioVista extends JDialogGenerico {

	private static final long serialVersionUID = 1L;

	private JComboBox<PersonaModelo> cbPersona;
	private JtextFieldGenerico tfCargo;
	private JtextFieldGenerico tfSector;
	private JtextFieldGenerico tfFuncion;
	private JCheckBox chEstado;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FuncionarioVista dialog = new FuncionarioVista();
					dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
					dialog.setControlador();
					dialog.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void setControlador() {
		new FuncionarioController(this);
	}

	public FuncionarioVista() {
		setTitle("Gestión de Funcionarios");

		// Label y Combo Persona
		JLabelGenerico lblPersona = new JLabelGenerico((String) null);
		lblPersona.setText("Persona:");
		lblPersona.setBounds(10, 30, 142, 25);
		getPanelFormulario().add(lblPersona);

		cbPersona = new JComboBox<>();
		cbPersona.setBounds(162, 30, 343, 25);
		getPanelFormulario().add(cbPersona);

		// Label y TextField Cargo
		JLabelGenerico lblCargo = new JLabelGenerico((String) null);
		lblCargo.setText("Cargo:");
		lblCargo.setBounds(10, 74, 142, 25);
		getPanelFormulario().add(lblCargo);

		tfCargo = new JtextFieldGenerico();
		tfCargo.setBounds(162, 74, 343, 25);
		getPanelFormulario().add(tfCargo);

		// Label y TextField Sector
		JLabelGenerico lblSector = new JLabelGenerico((String) null);
		lblSector.setText("Sector:");
		lblSector.setBounds(10, 118, 142, 25);
		getPanelFormulario().add(lblSector);

		tfSector = new JtextFieldGenerico();
		tfSector.setBounds(162, 118, 343, 25);
		getPanelFormulario().add(tfSector);

		// Label y TextField Función
		JLabelGenerico lblFuncion = new JLabelGenerico((String) null);
		lblFuncion.setText("Función:");
		lblFuncion.setBounds(10, 162, 142, 25);
		getPanelFormulario().add(lblFuncion);

		tfFuncion = new JtextFieldGenerico();
		tfFuncion.setBounds(162, 162, 343, 25);
		getPanelFormulario().add(tfFuncion);

		// Label y CheckBox Estado
		JLabelGenerico lblEstado = new JLabelGenerico((String) null);
		lblEstado.setText("Estado:");
		lblEstado.setBounds(10, 206, 142, 25);
		getPanelFormulario().add(lblEstado);

		chEstado = new JCheckBox("Activo");
		chEstado.setFont(new Font("Tahoma", Font.BOLD, 12));
		chEstado.setBounds(162, 209, 92, 20);
		getPanelFormulario().add(chEstado);
	}
	// --- GETTERS & SETTERS ---

	public JComboBox<PersonaModelo> getCbPersona() {
		return cbPersona;
	}

	public void setCbPersona(JComboBox<PersonaModelo> cbPersona) {
		this.cbPersona = cbPersona;
	}

	public JtextFieldGenerico getTfCargo() {
		return tfCargo;
	}

	public void setTfCargo(JtextFieldGenerico tfCargo) {
		this.tfCargo = tfCargo;
	}

	public JtextFieldGenerico getTfSector() {
		return tfSector;
	}

	public void setTfSector(JtextFieldGenerico tfSector) {
		this.tfSector = tfSector;
	}

	public JtextFieldGenerico getTfFuncion() {
		return tfFuncion;
	}

	public void setTfFuncion(JtextFieldGenerico tfFuncion) {
		this.tfFuncion = tfFuncion;
	}

	public JCheckBox getChEstado() {
		return chEstado;
	}

	public void setChEstado(JCheckBox chEstado) {
		this.chEstado = chEstado;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
