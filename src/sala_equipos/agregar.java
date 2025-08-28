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
public class agregar {
    public static void main (String[] args){
    conexion con=new conexion();
    Connection cn;
    Statement st;
    ResultSet rs;
    
    String nombre_sala = "sala 1";
    String nombre_equipo = "rayo x";
    String ubicacion = "piso 3";
    String estado = "disponible";
    String sql = "INSERT INTO sala_equipos (nombre_sala, nombre_equipo, ubicacion, estado) values ('"+nombre_sala+"','"+nombre_equipo+"','"+ubicacion+"','"+estado+"')";
    try{
     Class.forName("com.mysql.jdbc.Driver");
    }catch(ClassNotFoundException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);    
    }
    try{
    cn=con.getConection();
    st=cn.createStatement();
    st.executeUpdate(sql);
    rs=st.executeQuery("SELECT * FROM sala_equipos ");
    rs.next();
    
    do{
    System.out.println(rs.getInt("id_sala_equipos")+":"+rs.getString("nombre_sala")+"-"+rs.getString("nombre_equipo")+"-"+rs.getString("ubicacion")+rs.getString("estado"));
    
    }while (rs.next());
    
    
    }catch (SQLException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
    }
    
    }   
}
