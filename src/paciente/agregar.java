/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paciente;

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
    
    String nombre = "juana rivas";
    String cedula = "21345789";
    String direccion = "carrera 70 b 18";
    String celular = "3019808790";
    String correo = "juanarivas40@gmail.com";
    String sql = "INSERT INTO paciente (nombre, cedula, direccion, celular, correo) values ('"+nombre+"','"+cedula+"','"+direccion+"','"+celular+"','"+correo+"')";
    try{
     Class.forName("com.mysql.jdbc.Driver");
    }catch(ClassNotFoundException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);    
    }
    try{
    cn=con.getConection();
    st=cn.createStatement();
    st.executeUpdate(sql);
    rs=st.executeQuery("SELECT * FROM paciente ");
    rs.next();
    
    do{
    System.out.println(rs.getInt("id_paciente")+":"+rs.getString("nombre")+"-"+rs.getString("cedula")+"-"+rs.getString("direccion")+"-"+rs.getString("celular")+"-"+rs.getString("correo"));
    
    }while (rs.next());
    
    
    }catch (SQLException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
    }
    
    }   
}
