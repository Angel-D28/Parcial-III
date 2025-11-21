package co.edu.uniquindio.poo.parcial_iii.Model;

public class PediatraDecorator extends EspecialistaDecorator {

    public PediatraDecorator(EspecialistaComponent especialista) {
        super(especialista);
    }

    @Override
    protected TipoEspecialidad getRol() {
        return TipoEspecialidad.PEDIATRIA;
    }

    @Override
    protected String getMensajeRol() {
        return "Brinda seguimiento integral a pacientes en edad infantil y adolescente.";
    }
}

