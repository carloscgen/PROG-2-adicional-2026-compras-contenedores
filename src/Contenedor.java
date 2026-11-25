import java.util.ArrayList;
import java.util.List;

public class Contenedor extends ElementoEnvio {
  private List<ElementoEnvio> elementos;

  public Contenedor() {
    this.elementos = new ArrayList<>();
  }

  public List<ElementoEnvio> getElementoEnvios() {
    return new ArrayList<>(this.elementos);
  }

  public String getCiudadDestino() {
    if (elementos.isEmpty()) {
      return null;
    }
    return elementos.get(0).getCiudadDestino();

  }

  public double getTiempoEstimadoEntrega() {
    double tiempoTotal = 0;

    for (ElementoEnvio elementoEnvio : elementos) {
      if (elementoEnvio.getTiempoEstimadoEntrega() > tiempoTotal) {
        tiempoTotal = elementoEnvio.getTiempoEstimadoEntrega();

      }
    }
    return tiempoTotal;
  }

  public boolean estaEntregado() {
    for (ElementoEnvio elementoEnvio : elementos) {
      if (!elementoEnvio.estaEntregado()) {
        return false;
      }
    }
    return true;
  }

  public void agregarElemento(ElementoEnvio el) {
    if (elementos.isEmpty()) {
      elementos.add(el);
      return;
    }

    String ciudadContenedor = this.getCiudadDestino();
    String ciudadDestinoElemento = el.getCiudadDestino();
    // un elemento sin ciudad (contenedor vacío) no se agrega
    if (ciudadDestinoElemento == null) {
      return;
    }

    // se agrega si la ciudad del contenedor
    // coincide con la del elemento
    if ((ciudadContenedor.equals(ciudadDestinoElemento))) {
      elementos.add(el);
    }
  }

  public int contarCompras(Condicion c) {
    int total = 0;

    for (ElementoEnvio elementoEnvio : elementos) {
      total += elementoEnvio.contarCompras(c);
    }
    return total;
  }

  protected Contenedor crearCopiaVacia() {
    return new Contenedor();
  }

  public ElementoEnvio getCopia() {

    Contenedor contenedorVacio = crearCopiaVacia();

    for (ElementoEnvio elementoEnvio : elementos) {
      contenedorVacio.agregarElemento(elementoEnvio.getCopia());
    }
    return contenedorVacio;
  }

  public ElementoEnvio getCopia(Condicion c) {
    Contenedor contenedorVacio = crearCopiaVacia();
    for (ElementoEnvio el : elementos) {
      ElementoEnvio elementoCopia = el.getCopia(c);
      if (elementoCopia != null) {
        contenedorVacio.agregarElemento(elementoCopia);
      }
    }
    if (!contenedorVacio.elementos.isEmpty()) {
      return contenedorVacio;
    }
    return null;
  }
}