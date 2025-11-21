package co.edu.uniquindio.poo.parcial_iii.Model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Especialista extends Medico implements EspecialistaComponent {
    private final TipoEspecialidad especialidadPrincipal;

    public Especialista(TipoEspecialidad especialidadPrincipal,
                        String nombre,
                        String apellido,
                        String usuario,
                        String contrasenia,
                        String telefono,
                        String email) {
        super(nombre, apellido, usuario, contrasenia, telefono, email);
        this.especialidadPrincipal = especialidadPrincipal;
    }

    public TipoEspecialidad getEspecialidadPrincipal() {
        return especialidadPrincipal;
    }

    @Override
    public List<TipoEspecialidad> getEspecialidades() {
        ArrayList<TipoEspecialidad> especialidades = new ArrayList<>();
        if (especialidadPrincipal != null) {
            especialidades.add(especialidadPrincipal);
        }
        return especialidades;
    }

    @Override
    public String describirFunciones() {
        if (especialidadPrincipal == null) {
            return "Especialista sin rol principal asignado.";
        }
        return "Especialista principal en " + especialidadPrincipal.getDescripcion() + ".";
    }

    public EspecialistaComponent conRolAdicional(TipoEspecialidad tipoEspecialidad) {
        return EspecialistaRoleFactory.aplicarRol(this, tipoEspecialidad);
    }

    public EspecialistaComponent conRolesAdicionales(Collection<TipoEspecialidad> roles) {
        return EspecialistaRoleFactory.aplicarRoles(this, roles);
    }
}
