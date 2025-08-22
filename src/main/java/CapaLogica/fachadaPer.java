/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;
import CapaPersistencia.guardarPersona;

/**
 *
 * @author sebas
 */
public class fachadaPer {
    public void GuardarPesonas (Persona pers) throws Exception{
        guardarPersona per = new guardarPersona();
        per.GuardarPersonas(pers);
    }
}
