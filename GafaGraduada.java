package ud6.examen.gallego;

public class GafaGraduada extends Gafa {

	
	GafaGraduada(Montura montura, Lente lenteIzq, Lente lenteDer, double coste, double precio) {
		super(montura, lenteIzq, lenteDer, coste, precio);
		tipoGafa = TipoGafa.GRADUADA;
	}
	public TipoGafa getTipoGafa() {
		return tipoGafa;
	}
	@Override
	public double aplicaDescuento() {
		return this.precio - (this.precio * 0.10);
		
	}
	@Override
	public String toString() {
		return "GafaGraduada [montura=" + montura + ", lenteDer=" + lenteDer + ", lenteIzq=" + lenteIzq + ", coste="
				+ coste + ", precio=" + precio + ", tipoGafa=" + tipoGafa + "]";
	}



}
