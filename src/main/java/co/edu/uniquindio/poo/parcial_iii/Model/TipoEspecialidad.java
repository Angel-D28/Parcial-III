package co.edu.uniquindio.poo.parcial_iii.Model;

public enum TipoEspecialidad {
    CARDIOLOGIA("Cardiología"),
    NEUROLOGIA("Neurología"),
    PEDIATRIA("Pediatría");

    private final String descripcion;

    TipoEspecialidad(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
