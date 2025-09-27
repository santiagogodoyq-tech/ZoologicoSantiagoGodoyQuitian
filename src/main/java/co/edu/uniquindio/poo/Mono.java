package co.edu.uniquindio.poo;

import javax.swing.*;

public class Mono extends Animal {
    private String filo;
    public Mono(String nombre, String tipo, String raza, String codigo, String sonido, String filo) {
        super(nombre, tipo, raza, codigo, sonido);
        this.filo = filo;
    }
    public String getFilo() {
        return filo;
    }
    public void setFilo(String filo) {
        this.filo = filo;
    }
    public String toString() {
        String respuesta = "Animal: "+tipo+" \n raza: "+raza+"\n codigo:"+codigo+"\n nombre:"+nombre+"\n filo:"+filo+"\n";
        return respuesta;
    }
}
