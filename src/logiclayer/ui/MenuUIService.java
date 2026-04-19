package logiclayer.ui;

import javax.swing.JOptionPane;

/**
 * Servicio de interfaz de usuario basado en JOptionPane.
 * Contiene todos los menús de navegación del sistema.
 */
public class MenuUIService {

    private static final String TITULO = "Sistema de Tickets de Conciertos";
    private static final String NO_IMPLEMENTADO = "Función no implementada.";

    /**
     * Muestra el menú principal del sistema.
     */
    public void mostrarMenuPrincipal() {
        boolean continuar = true;
        while (continuar) {
            String[] opciones = {
                    "Comprador",
                    "Administrador",
                    "Organizador",
                    "Personal de acceso",
                    "Salir"
            };

            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Bienvenido al Sistema de Tickets de Conciertos\n\nSeleccione su rol:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0:
                    mostrarMenuComprador();
                    break;
                case 1:
                    mostrarMenuAdministrador();
                    break;
                case 2:
                    mostrarMenuOrganizador();
                    break;
                case 3:
                    mostrarMenuPersonalAcceso();
                    break;
                default:
                    continuar = false;
                    break;
            }
        }
    }

    // ======================== MENÚ COMPRADOR ========================

    private void mostrarMenuComprador() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Menú Comprador ===\n\n"
                    + "1. Visualizar conciertos\n"
                    + "2. Ver disponibilidad de tickets\n"
                    + "3. Seleccionar sector\n"
                    + "4. Comprar tickets\n"
                    + "5. Comprar merchandising\n"
                    + "6. Reservar transporte\n"
                    + "7. Reservar estacionamiento\n"
                    + "0. Volver al menú principal";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    visualizarConciertos();
                    break;
                case "2":
                    verDisponibilidad();
                    break;
                case "3":
                    seleccionarSector();
                    break;
                case "4":
                    comprarTickets();
                    break;
                case "5":
                    comprarMerchandising();
                    break;
                case "6":
                    reservarTransporte();
                    break;
                case "7":
                    reservarEstacionamiento();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    /** RFC1: Visualizar conciertos disponibles. */
    private void visualizarConciertos() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Visualizar conciertos disponibles]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC3: Ver disponibilidad de tickets en tiempo real. */
    private void verDisponibilidad() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Ver disponibilidad de tickets]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC4: Seleccionar sector de la entrada. */
    private void seleccionarSector() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Seleccionar sector (VIP, Platea, Campo)]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC5-RFC8: Comprar tickets (formulario, generación de ticket digital, confirmación). */
    private void comprarTickets() {
        // Muestra formulario de compra como maqueta
        JOptionPane.showMessageDialog(null,
                NO_IMPLEMENTADO + "\n\n[Comprar tickets]\n"
                        + "- Ingresar datos del comprador (nombre, apellido, email, documento)\n"
                        + "- Seleccionar cantidad (máx. 6 por concierto)\n"
                        + "- Seleccionar método de pago\n"
                        + "- Generar ticket digital (QR/código de barras)\n"
                        + "- Enviar confirmación por email/SMS",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC11: Comprar merchandising del evento. */
    private void comprarMerchandising() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Comprar merchandising del evento]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC13: Reservar transporte hacia el concierto. */
    private void reservarTransporte() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Reservar transporte al concierto]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFC12: Reservar estacionamiento para el evento. */
    private void reservarEstacionamiento() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Reservar estacionamiento]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    // ======================== MENÚ ADMINISTRADOR ========================

    private void mostrarMenuAdministrador() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Menú Administrador ===\n\n"
                    + "1. Crear concierto\n"
                    + "2. Modificar concierto\n"
                    + "3. Definir sectores\n"
                    + "4. Definir capacidad de sectores\n"
                    + "5. Bloquear o liberar tickets\n"
                    + "6. Visualizar disponibilidad de tickets\n"
                    + "7. Administrar merchandising\n"
                    + "8. Administrar estacionamientos\n"
                    + "9. Administrar transportes\n"
                    + "0. Volver al menú principal";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    crearConcierto();
                    break;
                case "2":
                    modificarConcierto();
                    break;
                case "3":
                    definirSectores();
                    break;
                case "4":
                    definirCapacidadSectores();
                    break;
                case "5":
                    bloquearLiberarTickets();
                    break;
                case "6":
                    visualizarDisponibilidadAdmin();
                    break;
                case "7":
                    administrarMerchandising();
                    break;
                case "8":
                    administrarEstacionamientos();
                    break;
                case "9":
                    administrarTransportes();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    /** RFA1: Crear concierto (artista, fecha, hora, lugar, capacidad, sectores). */
    private void crearConcierto() {
        JOptionPane.showMessageDialog(null,
                NO_IMPLEMENTADO + "\n\n[Crear concierto]\n"
                        + "- Artista, fecha, hora, lugar\n"
                        + "- Capacidad total\n"
                        + "- Configuración inicial de sectores\n"
                        + "- Validar que no exista otro concierto en mismo lugar, fecha y hora",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA2: Modificar concierto existente. */
    private void modificarConcierto() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Modificar concierto]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA3: Definir sectores del concierto (VIP, platea, campo, etc.). */
    private void definirSectores() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Definir sectores del concierto]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA4: Definir capacidad de cada sector. */
    private void definirCapacidadSectores() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Definir capacidad de sectores]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA5: Bloquear o liberar tickets. */
    private void bloquearLiberarTickets() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Bloquear o liberar tickets]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA6: Visualizar disponibilidad de tickets (paneles/reportes). */
    private void visualizarDisponibilidadAdmin() {
        JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Visualizar disponibilidad de tickets]",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    /** RFA7: Administrar merchandising (agregar, modificar, eliminar productos). */
    private void administrarMerchandising() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Administrar Merchandising ===\n\n"
                    + "1. Agregar producto\n"
                    + "2. Modificar producto\n"
                    + "3. Eliminar producto\n"
                    + "4. Ver productos\n"
                    + "0. Volver";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Agregar producto de merchandising]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Modificar producto de merchandising]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Eliminar producto de merchandising]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Ver productos de merchandising]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    /** RFA8: Administrar estacionamientos (cantidad, ubicación, precio). */
    private void administrarEstacionamientos() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Administrar Estacionamientos ===\n\n"
                    + "1. Agregar estacionamiento\n"
                    + "2. Modificar estacionamiento\n"
                    + "3. Eliminar estacionamiento\n"
                    + "4. Ver estacionamientos\n"
                    + "0. Volver";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Agregar estacionamiento]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Modificar estacionamiento]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Eliminar estacionamiento]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Ver estacionamientos]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    /** RFA9: Administrar transportes (tipo, punto de salida, horario, capacidad, costo). */
    private void administrarTransportes() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Administrar Transportes ===\n\n"
                    + "1. Agregar transporte\n"
                    + "2. Modificar transporte\n"
                    + "3. Eliminar transporte\n"
                    + "4. Ver transportes\n"
                    + "0. Volver";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Agregar transporte]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Modificar transporte]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Eliminar transporte]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Ver transportes]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    // ======================== MENÚ ORGANIZADOR ========================

    private void mostrarMenuOrganizador() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Menú Organizador ===\n\n"
                    + "1. Crear concierto\n"
                    + "2. Modificar concierto\n"
                    + "3. Administrar información del evento\n"
                    + "0. Volver al menú principal";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Crear concierto - Organizador]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Modificar concierto - Organizador]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Administrar información del evento]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }

    // ======================== MENÚ PERSONAL DE ACCESO ========================

    private void mostrarMenuPersonalAcceso() {
        boolean continuar = true;
        while (continuar) {
            String menu = "=== Menú Personal de Acceso ===\n\n"
                    + "1. Validar ticket (QR/código de barras)\n"
                    + "2. Gestionar fila virtual\n"
                    + "0. Volver al menú principal";

            String input = JOptionPane.showInputDialog(null, menu, TITULO, JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.equals("0")) {
                continuar = false;
                continue;
            }

            switch (input) {
                case "1":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Validar ticket - escaneo QR/código de barras]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, NO_IMPLEMENTADO + "\n\n[Gestionar fila virtual]",
                            TITULO, JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", TITULO, JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }
}

