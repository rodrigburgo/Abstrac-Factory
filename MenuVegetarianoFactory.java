/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vegetariano;

import base.Bebida;
import base.Entrada;
import base.MenuFactory;
import base.PlatoPrincipal;
import base.Postre;

/**
 *
 * @author rodri
 */
public class MenuVegetarianoFactory implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new EntradaVegetariana();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoVegetariano();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaVegetariana();
    }

    @Override
    public Postre crearPostre() {
        return new PostreVegetariano();
    }
}
