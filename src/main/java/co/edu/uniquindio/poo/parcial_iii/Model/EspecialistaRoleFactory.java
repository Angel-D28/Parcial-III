package co.edu.uniquindio.poo.parcial_iii.Model;

import java.util.Collection;

public final class EspecialistaRoleFactory {

    private EspecialistaRoleFactory() {
    }

    public static EspecialistaComponent aplicarRol(EspecialistaComponent especialista, TipoEspecialidad rol) {
        if (rol == null) {
            return especialista;
        }
        return switch (rol) {
            case CARDIOLOGIA -> new CardiologoDecorator(especialista);
            case NEUROLOGIA -> new NeurologoDecorator(especialista);
            case PEDIATRIA -> new PediatraDecorator(especialista);
        };
    }

    public static EspecialistaComponent aplicarRoles(EspecialistaComponent especialista,
                                                     Collection<TipoEspecialidad> roles) {
        EspecialistaComponent resultado = especialista;
        if (roles != null) {
            for (TipoEspecialidad rol : roles) {
                resultado = aplicarRol(resultado, rol);
            }
        }
        return resultado;
    }
}

