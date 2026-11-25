public class ContenedorExpress extends Contenedor {
    private int tiempoResta;
    private final static int TIEMPO_MINIMO = 1;

    public ContenedorExpress(int tiempoResta) {
        this.tiempoResta = tiempoResta;
    }

    public double getTiempoEstimadoEntrega() {
        double tiempoEstimadoContenedor = super.getTiempoEstimadoEntrega();
        double tiempoEntregaFinal = tiempoEstimadoContenedor - tiempoResta;

        if (tiempoEntregaFinal > TIEMPO_MINIMO) {
            return tiempoEntregaFinal;
        }

        return TIEMPO_MINIMO;
    }

    public Contenedor crearCopiaVacia() {
        return new ContenedorExpress(tiempoResta);
    }

}
