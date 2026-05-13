package data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import conexion.Conexion;
import entidades.DetalleVentas;

public class DataDetalleVentas {

	Conexion c = new Conexion();
	private DetalleVentas dv;

	public boolean actualizarStock(int idProducto, int cantidadVendida) {
		PreparedStatement ps = null;
		try {
			String sql = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
			ps = c.conectar().prepareStatement(sql);
			ps.setInt(1, cantidadVendida);
			ps.setInt(2, idProducto);
			
			return ps.executeUpdate() > 0;
			
		} catch (Exception e) {
			System.err.println("Error al actualizar stock: " + e.getMessage());
			return false;
		} finally {
			try {
				if (ps != null) ps.close();
			} catch (SQLException e2) {}
		}
	}

	public boolean insertarDetalle(DetalleVentas detalleVentas) {
		PreparedStatement ps = null;
		try {
		    String sql = "INSERT INTO detalle_ventas (id_venta, id_producto, cantidad, precio_venta) VALUES (?, ?, ?, ?)";
		    ps = c.conectar().prepareStatement(sql);
		    ps.setInt(1, dv.getIdVenta());
		    ps.setInt(2, dv.getIdProducto());
		    ps.setInt(3, dv.getCantidad());
		    ps.setDouble(4, dv.getPrecioVenta()); 
		    if (ps.executeUpdate() > 0) {
		        return actualizarStock(dv.getIdProducto(), dv.getCantidad());
		    }
		    return false;

		} catch (Exception e) {
		    System.err.println("Error en DataDetalleVentas (insertar): " + e.getMessage());
		    e.printStackTrace();
		    return false;
		} 
		}
	}
