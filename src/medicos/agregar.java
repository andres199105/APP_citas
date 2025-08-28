/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medicos;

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
    
    String nombre = "gregorio ruiz";
    String cedula = "70987890";
    String telefono = "3009876543";
    String correo = "gregoru1987@gmail.com";
    String sql = "INSERT INTO medicos (nombre, cedula, telefono, correo) values ('"+nombre+"','"+cedula+"','"+telefono+"','"+correo+"')";
    try{
     Class.forName("com.mysql.jdbc.Driver");
    }catch(ClassNotFoundException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);    
    }
    try{
    cn=con.getConection();
    st=cn.createStatement();
    st.executeUpdate(sql);
    rs=st.executeQuery("SELECT * FROM medicos ");
    rs.next();
    
    do{
    System.out.println(rs.getInt("id_medicos")+":"+rs.getString("nombre")+"-"+rs.getString("cedula")+"-"+rs.getString("telefono")+"-"+rs.getString("correo"));
    
    }while (rs.next());
    
    
    }catch (SQLException ex){
        Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
    }
    
    }   
}

