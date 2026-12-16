
import java.sql.Connection;
import java.sql.DriverManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author junoe
 ||*/
public class Conexion {
    public static final String url = "jdbc:mysql://localhost:3306/control_escolar";
    public static final String usuario = "root";
    public static final String psw =  "";      
    
    public Connection getConectar(){
        
       Connection cn = null;//variable que tiene 2 valores, si hay o no hay conecciom
        try{//llamammos  a la clase que maneja el driver
       Class.forName("com.mysql.cj.jdbc.Driver");
      cn = (Connection)DriverManager.getConnection("jdbc:mysql://localhost:3306/control_escolar","root","");
      if (cn != null){
          System.out.print("CONEXION ESTABLECIDA");
      }
        }catch(Exception e){
            System.out.println(String.valueOf(e));
        }
        return cn;
    }
}
