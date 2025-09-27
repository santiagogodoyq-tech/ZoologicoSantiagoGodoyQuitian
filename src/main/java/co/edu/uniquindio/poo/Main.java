package co.edu.uniquindio.poo;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
    Zoologico zoologico = new Zoologico("Zoo UQ","Armenia, Colombia");
    Animal mono = new Mono("patroclo", "mono", "orangutan", "357678","chillido", "pygmaeus");
    Animal pajaro = new Pajaro("preto", "pajaro", "ruiseñor", "214342","gorjeo","fina");
    Animal zorro = new Zorro("endro", "zorro", "zorro rojo", "23523","ladrido agudo","rojo");
    Animal alpaca = new Alpaca("perine", "alpaca", "huacaya", "782734","humkming",0.87);
    Animal zorro1 = new Zorro("magdalena", "zorro", "zorro artico", "87234","ladrido agudo","blanco");
    zoologico.agregarAnimal(mono);
    zoologico.agregarAnimal(pajaro);
    zoologico.agregarAnimal(zorro);
    zoologico.agregarAnimal(alpaca);
    zoologico.agregarAnimal(zorro1);
    JOptionPane.showMessageDialog(null, zoologico);
    zoologico.hacerSonido();
    }
}