package userlayer;

import logiclayer.ui.MenuUIService;

/**
 * Punto de entrada de la aplicación.
 * Inicializa los componentes y lanza el menú principal.
 */
public class Main {

    public static void main(String[] args) {
        MenuUIService menuUIService = new MenuUIService();
        menuUIService.mostrarMenuPrincipal();
    }
}

