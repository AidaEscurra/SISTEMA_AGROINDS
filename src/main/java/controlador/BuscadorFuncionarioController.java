package controlador;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import dao.FuncionarioDAO;
import interfaces.InterfaceFuncionario;
import modelo.FuncionarioModelo;
import tablas.ModeloTablaFuncionario;
import vista.BuscadorFuncionarioVista;

public class BuscadorFuncionarioController {

	private ModeloTablaFuncionario modeloTablaFuncionario;
	private List<FuncionarioModelo> funcionarios;
	private FuncionarioDAO dao;
	private BuscadorFuncionarioVista ventana;
	private InterfaceFuncionario interfaz;

	public void setInterfaz(InterfaceFuncionario interfazFuncionario) {
		this.interfaz = interfazFuncionario;
	}

	public BuscadorFuncionarioController(BuscadorFuncionarioVista buscadorFuncionarioVentana) {
		super();
		this.ventana = buscadorFuncionarioVentana;
		dao = new FuncionarioDAO();
		inicializarTabla();
		setUpEvents();
		ventana.getLblavisos().setText("Permite la búsqueda por C.I., nombre y apellido");
	}

	private void inicializarTabla() {
		modeloTablaFuncionario = new ModeloTablaFuncionario();
		ventana.getTable().setModel(modeloTablaFuncionario);
		this.ventana.getTable().getColumnModel().getColumn(0).setPreferredWidth(10);
		this.ventana.getTable().getColumnModel().getColumn(1).setPreferredWidth(250);
		this.ventana.getTable().getColumnModel().getColumn(2).setPreferredWidth(10);
		DefaultTableCellRenderer tcr = new DefaultTableCellRenderer();
		tcr.setHorizontalAlignment(SwingConstants.CENTER);
		this.ventana.getTable().getColumnModel().getColumn(0).setCellRenderer(tcr);
		this.ventana.getTable().getColumnModel().getColumn(2).setCellRenderer(tcr);
	}

	private void setUpEvents() {
		ventana.getTable().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2)
					seleccionarRegistro();
			}
		});
		ventana.getTfBuscador().addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					filtrarRegistros();
				}
			}
		});
	}

	private void filtrarRegistros() {
		funcionarios = dao.buscarPorFiltro(ventana.getTfBuscador().getText());
		modeloTablaFuncionario.setLista(funcionarios);
	}

	private void seleccionarRegistro() {
		if (ventana.getTable().getSelectedRow() < 0)
			return;
		interfaz.seleccionarFuncionario(funcionarios.get(ventana.getTable().getSelectedRow()));
		ventana.dispose();
	}
}
