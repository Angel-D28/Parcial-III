package co.edu.uniquindio.poo.parcial_iii.Model;

public class MedicoGeneral extends Medico{

    public MedicoGeneral(String nombre, String apellido, String usuario , String contrasenia,String telefono, String email) {
        super(nombre , apellido, usuario , contrasenia, telefono, email);
    }

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    @Override
    public void setApellido(String apellido) {
        super.setApellido(apellido);
    }

    @Override
    public void setId(String id) {
        super.setId(id);
    }

    @Override
    public void setUsuario(String usuario) {
        super.setUsuario(usuario);
    }

    @Override
    public void setContrasenia(String contrasenia) {
        super.setContrasenia(contrasenia);
    }
}
