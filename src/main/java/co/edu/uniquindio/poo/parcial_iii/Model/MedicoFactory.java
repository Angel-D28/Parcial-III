package co.edu.uniquindio.poo.parcial_iii.Model;

public class MedicoFactory {

    public static Medico createMedico(
            boolean esEspecialista,
            String nombre,
            String apellido,
            String usuario,
            String contrasenia,
            String telefono,
            String email,
            TipoEspecialidad especialidad) {

        if (esEspecialista) {
            return new Especialista(especialidad, nombre, apellido, usuario, contrasenia, telefono, email);
        }

        return new MedicoGeneral(nombre, apellido, usuario, contrasenia, telefono, email);
    }
}
