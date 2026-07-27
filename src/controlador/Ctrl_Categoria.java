package controlador;

import com.mysql.jdbc.ResultSetRow;
import conexion.Conexion;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.xml.transform.Result;
import modelo.Categoria;

public class Ctrl_Categoria {

    //metodo para registrar categoria
    public boolean guardar(Categoria objeto) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("insert into tb_categoria values (?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getDescripcion());
            consulta.setInt(3, objeto.getEstado());
            
            int filasAfectadas = consulta.executeUpdate();
            if (filasAfectadas > 0) {
                respuesta = true;
                
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al guardar Categoria: " + e);
        }
        return respuesta;
        
    }
    //metodo para comprobar si existe la categoria
    public boolean existeCategoria(String categoria) {
        boolean respuesta = false;
        String sql = "select descripcion from tb_categoria where descripcion = '" + categoria +"';";
        Statement st;
        
        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {   
                respuesta = true;
                
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar Categoria: " + e);
        }
        return respuesta;
        
    }
    //metodo para actualizar una nueva categoria
     public boolean actualizar(Categoria objeto, int idCategoria) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("update tb_categoria set descripcion=? where idCategoria ='" + idCategoria + "'");
            consulta.setString(1, objeto.getDescripcion());
            
            
            int filasAfectadas = consulta.executeUpdate();
            if (filasAfectadas > 0) {
                respuesta = true;
                
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar Categoria: " + e);
        }
        return respuesta;
        
    }
     
     //metodo para eliminar una nueva categoria
     public boolean eliminar(int idCategoria) {
        boolean respuesta = false;
        Connection cn = conexion.Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                     "DELETE FROM tb_categoria WHERE idCategoria =  ' " + idCategoria +" '");
        
        // Establecemos el valor del parámetro
        consulta.executeUpdate();
        
        

        if (consulta.executeUpdate()>0) {
            respuesta = true;
        }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar Categoria: " + e);
        }
        return respuesta;
        
    }
}
