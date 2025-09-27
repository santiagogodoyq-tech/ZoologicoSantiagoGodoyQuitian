package co.edu.uniquindio.poo;

import javax.swing.*;

public class Alpaca extends Animal {
    private double altura;
    public Alpaca(String nombre,String tipo ,String raza , String codigo,String sonido, double altura){
        super(nombre, tipo, raza, codigo, sonido);
        this.altura = altura;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public String toString() {
        String respuesta = "Animal: "+tipo+" \n raza: "+raza+"\n codigo:"+codigo+"\n nombre:"+nombre+"\n altura:"+altura+"\n ";
        return respuesta;
    }
}
