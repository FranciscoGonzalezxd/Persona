/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//jdbc:mysql://localhost:3306/persona?zeroDateTimeBehavior=CONVERT_TO_NULL
package CapaPersistencia;

import CapaExepcion.BDException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author sebas gimenez fran
 */
public class BaseDeDatos {
public static Connection getConnection() throws BDException{
    Connection con=null;
    try{
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/persona?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
    }catch (SQLException sqle){
        throw new BDException("Error de conexion de base de datos");
    }
    return con;
}
}
