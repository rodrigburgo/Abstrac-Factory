/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package base;

/**
 *
 * @author rodri
 */
public interface MenuFactory {

    Entrada crearEntrada();

    PlatoPrincipal crearPlatoPrincipal();

    Bebida crearBebida();

    Postre crearPostre();
}
