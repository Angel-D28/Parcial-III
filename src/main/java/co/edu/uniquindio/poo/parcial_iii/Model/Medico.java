package co.edu.uniquindio.poo.parcial_iii.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Medico {
    private final String nombre;
    private final String apellido;
    private final String id;
    private final String usuario;
    private final String contrasenia;
    private final ArrayList<Paciente> pacientes;

    public Medico(String nombre, String apellido, String usuario, String contrasenia){
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = String.valueOf(UUID.randomUUID());
        this.usuario = usuario;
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

    public String getUsuario() {
        return usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public List<Paciente> getPacientes() {
        return new ArrayList<>(pacientes);
    }

    public void agregarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo");
        }
        pacientes.add(paciente);
    }
}
