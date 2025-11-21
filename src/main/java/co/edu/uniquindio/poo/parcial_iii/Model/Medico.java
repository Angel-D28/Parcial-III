package co.edu.uniquindio.poo.parcial_iii.Model;


import java.util.ArrayList;
import java.util.UUID;

public abstract class Medico {
    private String nombre;
    private String apellido;
    private String id;
    private String usuario;
    private String contrasenia;
    private String telefono;
    private String email;
    private ArrayList<Paciente> pacientes;

    public Medico(String nombre, String apellido, String ususario, String contrasenia,String telefono ,String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = String.valueOf(UUID.randomUUID());
        this.usuario = ususario;
        this.telefono = telefono;
        this.email = email;
        this.contrasenia = contrasenia;
        this.pacientes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
