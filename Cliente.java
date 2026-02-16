/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import base.Bebida;
import base.Entrada;
import base.MenuFactory;
import base.PlatoPrincipal;
import base.Postre;

/**
 *
 * @author rodri
 */
public class Cliente {

    private Entrada entrada;
    private PlatoPrincipal plato;
    private Bebida bebida;
    private Postre postre;

    public void generarMenu(MenuFactory factory) {

        entrada = factory.crearEntrada();
        plato = factory.crearPlatoPrincipal();
        bebida = factory.crearBebida();
        postre = factory.crearPostre();
    }

    public void consumirEntrada() {
        System.out.println("Consumiento entrada: " + entrada.getNombre());
    }

    public void consumirPlato() {
        System.out.println("Consumiento plato principal: " + plato.getNombre());
    }

    public void consumirBebida() {
        System.out.println("Consumiento bebida: " + bebida.getNombre());
    }

    public void consumirPostre() {
        System.out.println("Consumiento postre: " + postre.getNombre());
    }
}
