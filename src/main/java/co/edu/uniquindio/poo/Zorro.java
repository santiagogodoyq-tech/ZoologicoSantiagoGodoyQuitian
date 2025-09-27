package co.edu.uniquindio.poo;

import javax.swing.*;

public class Zorro extends Animal {
    private String color;
    public Zorro( String nombre, String tipo,String raza, String codigo, String sonido, String color){
        super(nombre, tipo, raza, codigo,sonido);
        this.color = color;
    }
    public String getcolor() {
        return color;
    }
    public void setcolor(String color) {
        this.color = color;
    }
    public String toString() {
        String respuesta = "Animal: "+tipo+" \n raza: "+raza+"\n codigo:"+codigo+"\n nombre:"+nombre+"\n color:"+color+"\n";
        return respuesta;
    }
}
