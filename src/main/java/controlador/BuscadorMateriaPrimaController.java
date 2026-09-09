package controlador;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import dao.MateriaPrimaDAO;
import interfaces.InterfaceMateriaPrima;
import modelo.MateriaPrimaModelo;
import tablas.ModeloTablaMateriaPrima;
import vista.BuscadorMateriaPrimaVista;

public class BuscadorMateriaPrimaController {

	private ModeloTablaMateriaPrima modeloTablaMateriaPrima;
	private List<MateriaPrimaModelo> materiasPrimas;
	private MateriaPrimaDAO dao;
	private BuscadorMateriaPrimaVista ventana;
	private InterfaceMateriaPrima interfaz;

	public void setInterfaz(InterfaceMateriaPrima interfazMateriaPrima) {
		this.interfaz = interfazMateriaPrima;
	}

	public BuscadorMateriaPrimaController(BuscadorMateriaPrimaVista buscadorMateriaPrimaVentana) {
		super();
		this.ventana = buscadorMateriaPrimaVentana;
		dao = new MateriaPrimaDAO();
		inicializarTabla();
		setUpEvents();
		ventana.getLblavisos().setText("Permite la búsqueda por código y descripción de materia prima");
	}

	private void inicializarTabla() {
		modeloTablaMateriaPrima = new ModeloTablaMateriaPrima();
		ventana.getTable().setModel(modeloTablaMateriaPrima);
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
		materiasPrimas = dao.buscarPorFiltro(ventana.getTfBuscador().getText());
		modeloTablaMateriaPrima.setLista(materiasPrimas);
	}

	private void seleccionarRegistro() {
		if (ventana.getTable().getSelectedRow() < 0)
			return;
		interfaz.seleccionarMateriaPrima(materiasPrimas.get(ventana.getTable().getSelectedRow()));
		ventana.dispose();
	}
}