package co.edu.uniquindio.poo.parcial_iii.Model;

public class NeurologoDecorator extends EspecialistaDecorator {

    public NeurologoDecorator(EspecialistaComponent especialista) {
        super(especialista);
    }

    @Override
    protected TipoEspecialidad getRol() {
        return TipoEspecialidad.NEUROLOGIA;
    }

    @Override
    protected String getMensajeRol() {
        return "Atiende trastornos del sistema nervioso central y periférico.";
    }
}

