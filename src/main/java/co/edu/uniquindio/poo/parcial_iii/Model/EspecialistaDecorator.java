package co.edu.uniquindio.poo.parcial_iii.Model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public abstract class EspecialistaDecorator implements EspecialistaComponent {
    private final EspecialistaComponent especialista;

    protected EspecialistaDecorator(EspecialistaComponent especialista) {
        if (especialista == null) {
            throw new IllegalArgumentException("El especialista base no puede ser nulo.");
        }
        this.especialista = especialista;
    }

    protected EspecialistaComponent getEspecialista() {
        return especialista;
    }

    @Override
    public List<TipoEspecialidad> getEspecialidades() {
        Set<TipoEspecialidad> especialidades = new LinkedHashSet<>(especialista.getEspecialidades());
        especialidades.add(getRol());
        return new ArrayList<>(especialidades);
    }

    @Override
    public String describirFunciones() {
        return especialista.describirFunciones() + " " + getMensajeRol();
    }

    protected abstract TipoEspecialidad getRol();

    protected abstract String getMensajeRol();
}

