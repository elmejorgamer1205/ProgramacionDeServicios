package Ejercicios.pasoporpuente;

enum Sentido {
    NORTE_SUR("Norte -> Sur"),
    SUR_NORTE("Sur -> Norte");

    private final String etiqueta;

    Sentido(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}