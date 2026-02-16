/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gourmet;

import base.Bebida;
import base.Entrada;
import base.MenuFactory;
import base.PlatoPrincipal;
import base.Postre;
import gourmet.EntradaGourmet;
import gourmet.PostreGourmet;
import gourmet.BebidaGourmet;
import gourmet.PlatoGourmet;

/**
 *
 * @author rodri
 */
public class MenuGourmetFactory implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new EntradaGourmet();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new PlatoGourmet();
    }

    @Override
    public Bebida crearBebida() {
        return new BebidaGourmet();
    }

    @Override
    public Postre crearPostre() {
        return new PostreGourmet();
    }
}

