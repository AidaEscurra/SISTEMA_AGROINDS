package tablas;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import modelo.MateriaPrimaModelo;

public class ModeloTablaMateriaPrima extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private String[] columnas = { "Código", "Nombre", "Descripción", "Stock Actual", "Unidad Medida" };

	private List<MateriaPrimaModelo> lista = new ArrayList<MateriaPrimaModelo>();

	public void setLista(List<MateriaPrimaModelo> lista) {
		this.lista = lista;
		fireTableDataChanged();
	}

	@Override
	public int getRowCount() {
		return lista.size();
	}

	@Override
	public int getColumnCount() {
		return columnas.length;
	}

	@Override
	public String getColumnName(int column) {
		return columnas[column];
	}

	@Override
	public Object getValueAt(int fila, int columna) {

		MateriaPrimaModelo materiaPrima = lista.get(fila);

		switch (columna) {

		case 0:
			return materiaPrima.getIdMateriaPrima();

		case 1:
			return materiaPrima.getNombre();

		case 2:
			return materiaPrima.getDescripcion();

		case 3:
			return materiaPrima.getStockActual();

		case 4:
			return materiaPrima.getUnidadMedida();

		default:
			return null;
		}

	}

}