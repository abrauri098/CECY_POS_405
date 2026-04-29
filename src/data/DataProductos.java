package data;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import conexion.Conexion;
import entidades.Productos;

public class DataProductos {
	Conexion c= new Conexion();
	Productos p;
	

	public boolean insertarProducto(Productos productos) {
		PreparedStatement ps=null;
		try {
			ps=c.conectar().prepareStatement("INSERT INTO productos VALUES(null,?,?,?,?)");
			ps.setString(1, productos.getCodigoBarras());
			ps.setString(2, productos.getNombre());
			ps.setDouble(3, productos.getPrecioVenta());
			ps.setInt(4, productos.getStock());
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			return false;
		}
		
	}

	public ArrayList<Productos> cargarProductos() {
		PreparedStatement ps=null;
		ResultSet rs=null;
		ArrayList<Productos> ListaProductos=new ArrayList<Productos>();
		try {
			ps=c.conectar().prepareStatement("SELECT * FROM productos");
			rs=ps.executeQuery();
			while(rs.next()) {
				Productos pro= new Productos(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), 
						rs.getInt(5));
				ListaProductos.add(pro);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		return ListaProductos;
	}

	public boolean eliminarProducto(Productos productos) {
	    PreparedStatement ps = null;
	    try {
	        ps = c.conectar().prepareStatement("DELETE FROM productos WHERE id_producto=?");
	        ps.setInt(1, productos.getIdProducto()); 
	        
	        return ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    } 
	}

	public boolean actualizarProducto(Productos productos) {
	    PreparedStatement ps = null;
	    try {
	        ps = c.conectar().prepareStatement("UPDATE productos SET codigo_barras=?, nombre=?, precio_venta=?, stock=? WHERE id_producto=?");
	        ps.setString(1, productos.getCodigoBarras());
	        ps.setString(2, productos.getNombre());
	        ps.setDouble(3, productos.getPrecioVenta());
	        ps.setInt(4, productos.getStock());
	        ps.setInt(5, productos.getIdProducto());
	        
	        return ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}




	
	}

	


