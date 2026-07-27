package controlador;

import java.sql.Connection;  // Correcto, esto es estándar en JDBC


import java.sql.Statement;
import modelo.Usuario;
import conexion.Conexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


/**
 *
 * @author lenovo
 */
public class Ctrl_Usuario { 
        
    
    /**
     * **********************************************
     * //Método para guardar un nuevo Usuario
     * *************************************************
     */
    public boolean guardar(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            java.sql.PreparedStatement consulta = cn.prepareStatement("insert into tb_usuarios values (?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2, objeto.getNombre());
            consulta.setString(3, objeto.getApellido());
            consulta.setString(4, objeto.getUsuario());
            consulta.setString(5, objeto.getPassword());
            consulta.setString(6, objeto.getTelefono());
            consulta.setInt(7, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;

            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar Usuario " + e);
        }
        return respuesta;

    }

    /**
     * **********************************************
     * // ***********************************************
     */
    public boolean existeUsuario(String usuario) {
        boolean respuesta = false;
        String sql = "SELECT usuario FROM tb_usuarios WHERE usuario = '" + usuario + "'";

        Statement st;

        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                respuesta = true;

            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Usuario " + e);
        }
        return respuesta;

    }
    
    
    
    

    // metodo para iniciar sesion 
    public boolean loginUser(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar(); // Este es el método de conexión
        if (cn == null) {
            System.out.println("Error: No se pudo establecer la conexión.");
            JOptionPane.showMessageDialog(null, "No se pudo establecer la conexión con la base de datos.");
            return respuesta;  // Salir si no hay conexión
        }

        String sql = "select usuario, password from tb_usuarios where usuario = '"
                + objeto.getUsuario() + "' and password = '" + objeto.getPassword() + "'";
        Statement st;
        try {
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                respuesta = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error al iniciar sesión: " + e.getMessage());
        }
        return respuesta;
    }
    
      //metodo para actualizar un usuario

    public boolean actualizar(Usuario objeto, int idUsuario) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            java.sql.PreparedStatement consulta = cn.prepareStatement(
                    "UPDATE tb_usuarios SET nombre=?, apellido=?, usuario=?, password=?, telefono=?, estado=?  WHERE idUsuario = ' " + idUsuario + " '");
            consulta.setString(1, objeto.getNombre());
            consulta.setString(2, objeto.getApellido());
            consulta.setString(3, objeto.getUsuario());
            consulta.setString(4, objeto.getPassword());
            consulta.setString(5, objeto.getTelefono());
            consulta.setInt(6, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;

            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar Usuario: " + e);
        }
        return respuesta;

    }

    //metodo para eliminar un usuario
    //
    public boolean eliminar(int idUsuario) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            java.sql.PreparedStatement consulta = cn.prepareStatement(
                    "DELETE FROM tb_usuarios WHERE idUsuario =  ' " + idUsuario + " '");

            // Establecemos el valor del parámetro
            consulta.executeUpdate();
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar Cliente: " + e);
        }
        return respuesta;

    }

}
