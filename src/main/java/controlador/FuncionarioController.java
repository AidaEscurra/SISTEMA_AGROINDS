package controlador;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JOptionPane;

import dao.FuncionarioDAO;
import dao.PersonaDAO;
import interfaces.InterfaceABM;
import modelo.FuncionarioModelo;
import modelo.PersonaModelo;
import tablas.ModeloTablaFuncionario;
import vista.FuncionarioVista;

public class FuncionarioController implements InterfaceABM {

	private FuncionarioVista vista;
	private FuncionarioModelo funcionario;
	private FuncionarioDAO dao;
	private PersonaDAO personaDao;
	private List<FuncionarioModelo> funcionarios;
	private ModeloTablaFuncionario tabla;

	public FuncionarioController(FuncionarioVista vista) {
		super();
		this.vista = vista;
		this.vista.setInterfaceABM(this);
		this.dao = new FuncionarioDAO();
		this.personaDao = new PersonaDAO(); // Instanciamos el DAO de Persona
		this.tabla = new ModeloTablaFuncionario();
		this.vista.getTabla().setModel(tabla);

		cargarComboPersona(); // Cargar la lista en el JComboBox
		estadoInicial();
		cargarTabla("");
		setAcciones();
	}

	private void cargarComboPersona() {
		this.vista.getCbPersona().removeAllItems();
		List<PersonaModelo> personas = personaDao.buscarPorFiltro("");
		for (PersonaModelo p : personas) {
			this.vista.getCbPersona().addItem(p);
		}
		this.vista.getCbPersona().setSelectedIndex(-1);
	}

	private void setAcciones() {
		this.vista.getTabla().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					seleccionarRegistro();
				}
			}
		});
	}

	@SuppressWarnings("unchecked")
	private void cargarTabla(String filtro) {
		funcionarios = (List<FuncionarioModelo>) dao.buscarPorFiltro(filtro);
		tabla.setLista(funcionarios);
	}

	private void estadoInicial() {
		this.vista.getBtnNuevo().setEnabled(true);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);

		habilarCampos(false);
		limpiarCampos();
		funcionario = null;
	}

	@Override
	public void nuevo() {
		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnEliminar().setEnabled(false);
		this.vista.getBtnCancelar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(true);

		habilarCampos(true);
		limpiarCampos();

		funcionario = new FuncionarioModelo();
	}

	private void seleccionarRegistro() {
		int fila = this.vista.getTabla().getSelectedRow();
		if (fila < 0)
			return;

		funcionario = funcionarios.get(fila);

		if (funcionario.getPersona() != null) {
			this.vista.getCbPersona().setSelectedItem(funcionario.getPersona());
		}
		this.vista.getTfCargo().setText(funcionario.getCargo());
		this.vista.getTfSector().setText(funcionario.getSector());
		this.vista.getTfFuncion().setText(funcionario.getFuncion());
		this.vista.getChEstado().setSelected(funcionario.isEstado());

		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(true);
		this.vista.getBtnEliminar().setEnabled(true);
		this.vista.getBtnGuardar().setEnabled(false);
	}

	@Override
	public void editar() {
		habilarCampos(true);

		this.vista.getBtnNuevo().setEnabled(false);
		this.vista.getBtnEditar().setEnabled(false);
		this.vista.getBtnGuardar().setEnabled(true);
		this.vista.getBtnEliminar().setEnabled(false);
	}

	@Override
	public void guardar() {
		if (this.vista.getCbPersona().getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar una persona");
			return;
		}
		if (this.vista.getTfCargo().getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "El cargo es obligatorio");
			return;
		}

		funcionario.setPersona((PersonaModelo) this.vista.getCbPersona().getSelectedItem());
		funcionario.setCargo(this.vista.getTfCargo().getText().trim());
		funcionario.setSector(this.vista.getTfSector().getText().trim());
		funcionario.setFuncion(this.vista.getTfFuncion().getText().trim());
		funcionario.setEstado(this.vista.getChEstado().isSelected());

		if (funcionario.getIdFuncionario() == null) {
			funcionario.setFechaIngreso(LocalDate.now());
		}

		try {
			dao.guardar(funcionario);
			cargarTabla("");
			estadoInicial();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error al guardar el funcionario: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void eliminar() {
		if (funcionario == null)
			return;

		int confirmacion = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que deseas eliminar al funcionario?",
				"Atención", JOptionPane.YES_NO_OPTION);

		if (confirmacion == JOptionPane.YES_OPTION) {
			try {
				dao.eliminar(funcionario);
				estadoInicial();
				cargarTabla("");
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	@Override
	public void cancelar() {
		if (funcionario == null) {
			this.vista.dispose();
		} else {
			estadoInicial();
		}
	}

	@Override
	public void buscar() {
		cargarTabla(vista.getTfBuscador().getText());
	}

	private void habilarCampos(boolean estado) {
		this.vista.getCbPersona().setEnabled(estado);
		this.vista.getTfCargo().setEnabled(estado);
		this.vista.getTfSector().setEnabled(estado);
		this.vista.getTfFuncion().setEnabled(estado);
		this.vista.getChEstado().setEnabled(estado);
	}

	private void limpiarCampos() {
		this.vista.getTfCargo().setText("");
		this.vista.getTfSector().setText("");
		this.vista.getTfFuncion().setText("");
		this.vista.getChEstado().setSelected(true);
		this.vista.getCbPersona().setSelectedIndex(-1);
	}
	@Override
	@SuppressWarnings("unchecked")
	public void imprimirReporte() {
		List<FuncionarioModelo> datosReporte = (this.funcionarios != null && !this.funcionarios.isEmpty())
				? this.funcionarios
				: (List<FuncionarioModelo>) dao.buscarPorFiltro("");

		java.util.Map<String, Object> parametros = new java.util.HashMap<>();
		parametros.put("USUARIO_ACTUAL", "AidaEscurra");

		util.GeneradorReporte<FuncionarioModelo> generador = new util.GeneradorReporte<>();
		generador.generarReporte(datosReporte, parametros, "ReporteFuncionarios");

		if (generador.ventanaReporte != null) {
			generador.ventanaReporte.setVisible(true);
		}
	}
}