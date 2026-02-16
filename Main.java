/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author rodri
 */
import base.MenuFactory;
import vegetariano.MenuVegetarianoFactory;
import gourmet.MenuGourmetFactory;
import saludable.MenuSaludableFactory;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione el tipo de menu:");
        System.out.println("1. Menu Vegetariano");
        System.out.println("2. Menu Gourmet");
        System.out.println("3. Menu Saludable");

        int opcion = sc.nextInt();

        MenuFactory factory = null;

        switch (opcion) {
            case 1:
                factory = new MenuVegetarianoFactory();
                break;
            case 2:
                factory = new MenuGourmetFactory();
                break;
            case 3:
                factory = new MenuSaludableFactory();
                break;
            default:
                System.out.println("Opcion no valida");
                return;
        }

        Cliente cliente = new Cliente();
        cliente.generarMenu(factory);

        System.out.println("\n Que desea consumir?");
        System.out.println("1. Entrada");
        System.out.println("2. Plato principal");
        System.out.println("3. Bebida");
        System.out.println("4. Postre");
        System.out.println("5. Todo");

        int consumo = sc.nextInt();

        switch (consumo) {
            case 1:
                cliente.consumirEntrada();
                break;
            case 2:
                cliente.consumirPlato();
                break;
            case 3:
                cliente.consumirBebida();
                break;
            case 4:
                cliente.consumirPostre();
                break;
            case 5:
                cliente.consumirEntrada();
                cliente.consumirPlato();
                cliente.consumirBebida();
                cliente.consumirPostre();
                break;
            default:
                System.out.println("Opcion no valida");
        }

        sc.close();
    }
}
