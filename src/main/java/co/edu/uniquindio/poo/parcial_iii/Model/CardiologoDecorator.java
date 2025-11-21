package co.edu.uniquindio.poo.parcial_iii.Model;

public class CardiologoDecorator extends EspecialistaDecorator {

    public CardiologoDecorator(EspecialistaComponent especialista) {
        super(especialista);
    }

    @Override
    protected TipoEspecialidad getRol() {
        return TipoEspecialidad.CARDIOLOGIA;
    }

    @Override
    protected String getMensajeRol() {
        return "Capacitado para diagnosticar y tratar patologías del sistema cardiovascular.";
    }
}

