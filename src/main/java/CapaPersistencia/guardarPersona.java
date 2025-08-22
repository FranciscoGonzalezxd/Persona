/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaPersistencia;

import CapaLogica.Persona;
import CapaExepcion.BDException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author sebas fran gime
 */
public class guardarPersona {
    private static final String SQLGuardar = ("INSERT INTO persona.personas(Ci,Nombre,Apellido)VALUES (?,?,?)");
    
    public BaseDeDatos cone = new BaseDeDatos();
    public PreparedStatement ps;
    public ResultSet rs;
    
    public void GuardarPersonas (Persona per) throws Exception, BDException {
    try{
        int resultado = 0; //Variable que guarda datos
        Connection con = cone.getConnection();//se conecto
        ps=(PreparedStatement) con.prepareStatement(SQLGuardar);
                
        ps.setString (1, per.getCi());
        ps.setString(2, per.getNombre());
        ps.setString(3, per.getApellido());
        
        resultado=ps.executeUpdate();
    }catch(SQLException SQLE){
        throw new Exception("Fran dice que no te conectaste a la base de datos");
    }
    
}
}
