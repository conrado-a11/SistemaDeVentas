package controlador;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Categoria;
import modelo.Producto;

public class Ctrl_Producto {

    /**
     * ********************************************
     * Método para guardar un nuevo producto
     * *********************************************
     */
    //metodo para registrar categoria
    public boolean guardar(Producto objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_producto values (?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2, objeto.getNombre());
            consulta.setInt(3, objeto.getCantidad());
            consulta.setDouble(4, objeto.getPrecio());
            consulta.setString(5, objeto.getDescripcion());
            consulta.setInt(6, objeto.getPorcentajeIva());
            consulta.setInt(7, objeto.getIdCategoria());
            consulta.setInt(8, objeto.getEstado());

            int filasAfectadas = consulta.executeUpdate();
            if (filasAfectadas > 0) {
                respuesta = true;

            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar Producto: " + e);
        }
        return respuesta;

    }

    /**
     * **********************************************
     * //Método para comprobar si el producto ya esta registrado en la base de
     * datos ************************************************
     */
    public boolean existeProducto(String producto) {
        boolean respuesta = false;
        String sql = "select nombre  from tb_producto where nombre = '" + producto + "';";
        Statement st;

        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                respuesta = true;

            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Producto: " + e);
        }
        return respuesta;

    }
    //metodo para actualizar una nueva categoria

    public boolean actualizar(Producto objeto, int IdProducto) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE tb_producto SET nombre=?, cantidad=?, precio=?, descripcion=?, porcentajeIva=?, idCategoria=?, estado=? WHERE idProducto = ?");
            consulta.setString(1, objeto.getNombre());
            consulta.setInt(2, objeto.getCantidad());
            consulta.setDouble(3, objeto.getPrecio());
            consulta.setString(4, objeto.getDescripcion());
            consulta.setInt(5, objeto.getPorcentajeIva());
            consulta.setInt(6, objeto.getIdCategoria());
            consulta.setInt(7, objeto.getEstado());
            consulta.setInt(8, IdProducto);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;

            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar Producto: " + e);
        }
        return respuesta;

    }

    //metodo para eliminar un producto
    public boolean eliminar(int idProducto) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                    "DELETE FROM tb_producto WHERE idCategoria =  ' " + idProducto + " '");

            // Establecemos el valor del parámetro
            consulta.executeUpdate();
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar Producto: " + e);
        }
        return respuesta;

    }

    /**
     * ********************************************
     * Método para actualizar el Stock Producto
     * *********************************************
     */
    public boolean actualizarStock(Producto Object, int idProducto) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                    "update tb_producto set cantidad=? WHERE idProducto =  ' " + idProducto + " '");
            consulta.setInt(1, Object.getCantidad());
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error actualizar stock del producto: " + e);
        }
        return respuesta;
    }

}
