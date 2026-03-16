package ud6.examen.gallego;

public class GafaSol extends Gafa    {

private Proveedor prov;
 private TipoGafa tipoGafa;
	GafaSol(Montura montura, Lente lenteIzq, Lente lenteDer, double coste, double precio, Proveedor prov) {
		super(montura, lenteIzq, lenteDer, coste, precio);
		this.prov = prov;
		this.tipoGafa = TipoGafa.SOL;
	}
	public TipoGafa getTipoGafa() {
		return tipoGafa;
	}
	@Override
	public double aplicaDescuento() {
		return this.precio - (this.precio * 0.15);
	}
	
	@Override
	public String toString() {
		return "GafaSol [prov=" + prov + ", tipoGafa=" + tipoGafa + "]";
	}

	
}
