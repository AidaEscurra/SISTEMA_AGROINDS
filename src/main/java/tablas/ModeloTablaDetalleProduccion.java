package tablas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.DetalleProduccionModelo;

public class ModeloTablaDetalleProduccion extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private String[] columnas = { "Código", "ID Producción", "Materia Prima", "Cantidad Utilizada", "Unidad Medida" };

	private List<DetalleProduccionModelo> lista = new ArrayList<>();

	public void setLista(List<DetalleProduccionModelo> lista) {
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
		DetalleProduccionModelo detalle = lista.get(fila);

		switch (columna) {
		case 0:
			return detalle.getIdDetalle();
		case 1:
			return detalle.getProduccion() != null ? detalle.getProduccion().getIdProduccion() : "";
		case 2:
			return detalle.getMateriaPrima() != null ? detalle.getMateriaPrima().getNombre() : "";
		case 3:
			return detalle.getCantidadUtilizada();
		case 4:
			return detalle.getMateriaPrima() != null ? detalle.getMateriaPrima().getUnidadMedida() : "";
		default:
			return null;
		}
	}
}