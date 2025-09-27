package co.edu.uniquindio.poo;

import javax.swing.*;

public class Pajaro extends Animal {
    private String grosorPlumas;
    public Pajaro(String nombre, String tipo,String raza , String codigo,String sonido, String grosorPlumas) {
        super(nombre, tipo, raza, codigo,sonido);
        this.grosorPlumas = grosorPlumas;
    }
    public String getGrosorPlumas() {
        return grosorPlumas;
    }
    public void setGrosorPlumas(String grosorPlumas) {
        this.grosorPlumas = grosorPlumas;
    }
    public String toString() {
        String respuesta = "Animal: "+tipo+" \n raza: "+raza+"\n codigo:"+codigo+"\n nombre:"+nombre+"\n grosor de la pluma:"+grosorPlumas+"\n";
        return respuesta;
    }
}
