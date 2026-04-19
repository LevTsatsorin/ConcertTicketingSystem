package logiclayer.model;

import java.util.UUID;

/**
 * Clase base abstracta para todos los usuarios del sistema.
 * Subclases: Administrador, Organizador, Comprador.
 */
public abstract class Usuario {

    private final UUID idUsuario;
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String documento;

    protected Usuario(UUID idUsuario, String nombre, String apellido, String email, String documento) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.documento = documento;
    }

    /** Retorna el rol del usuario en el sistema. */
    public abstract String rol();

    /** Resumen del usuario para mostrar en pantalla. */
    public abstract String resumen();

    public UUID getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    public String getDocumento() {
        return documento;
    }
}

