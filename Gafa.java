package ud6.examen.gallego;

public abstract class Gafa implements Promocion {
protected Montura montura;
protected Lente lenteDer;
protected Lente lenteIzq;
protected  double coste;
protected double precio;
private int id;
private static int numGafas = 0;
protected  TipoGafa tipoGafa;

Gafa(Montura montura, Lente lenteIzq, Lente lenteDer, double coste, double precio){
	this.montura = montura;
	this.lenteDer = lenteDer;
	this.lenteIzq = lenteIzq;
	this.coste = coste;
	this.precio = precio;
	numGafas++;
	this.id = numGafas;
	}

public static int getNumGafas() {
	return numGafas;
	}

public TipoGafa getTipoGafa() {
	return tipoGafa;
	}

public double getCoste() {
	return coste;
}

@Override
public String toString() {
	return "Gafa [montura=" + montura + ", lenteDer=" + lenteDer + ", lenteIzq=" + lenteIzq + ", coste=" + coste
			+ ", precio=" + precio + ", id=" + id + ", tipoGafa=" + tipoGafa + "]";
}



}
