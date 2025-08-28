/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sala_equipos;

import conexion.conexion;
import java.sql.Connection; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author milto
 */
public class eliminar {
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        try{
            Class.forName("com.mysql.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);    
        }
        
        try{
            cn = con.getConection();
            st = cn.createStatement();

            // ✅ ELIMINAR (ejemplo: elimina al usuario con id_usuario = 1)
            String sqlEliminar = "DELETE FROM sala_equipos WHERE id_sala_equipos = 1";
            int filas = st.executeUpdate(sqlEliminar);
            if (filas > 0) {
                System.out.println("✅ Registro eliminado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró el registro para eliminar.");
            }

            // ✅ MOSTRAR los que quedan en la tabla
            rs = st.executeQuery("SELECT * FROM sala_equipos");
            while (rs.next()){
                System.out.println(
                    rs.getInt("id_sala_equipos")+": "+
                    rs.getString("nombre_sala")+" - "+
                    rs.getString("nombre_equipo")+" - "+
                    rs.getString("ubicacion")+" - "+
                    rs.getString("estado")
                );
            }

        }catch (SQLException ex){
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}

