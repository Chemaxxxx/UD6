package ud6.examen.gallego;
import java.util.*;
public class Optica {
private String nombre;
private String cif;
private Map<TipoGafa, Set<Gafa>> almacenGafas;
private int numGafas = 0;

Optica(String nombre, String cif){
	this.nombre = nombre;
	this.cif = cif;
	almacenGafas = new HashMap<>();
	}

public int cuantasGafas() {
	return numGafas;
	}

public void addGafa(TipoGafa tipo, Gafa g) {
		if(g.getTipoGafa().equals(tipo)) {
			if(!almacenGafas.containsKey(tipo))
				almacenGafas.put(tipo, new HashSet<>());
			
			almacenGafas.get(tipo).add(g);
			numGafas++;
		}
	}

public void delGafas(Gafa g) {
	
	Set<Gafa> gafas = new HashSet<>();
		for(TipoGafa tipo: almacenGafas.keySet()) {
			 gafas = almacenGafas.get(tipo);
		}
		
		for(Gafa gafa: gafas) {
			if(g.equals(gafa)) {
				gafas.remove(g);
				numGafas--;
			}
		}
	}

public double damePrecioGafa(Gafa g) {
		return g.aplicaDescuento();
	}



	 public void costeGafasByTipo(TipoGafa tipo){
		Set<Gafa>costeGafas = almacenGafas.get(tipo);
		
		double costeTotal = 0;
		for(Gafa g: costeGafas) {
			costeTotal += g.getCoste();
		}
		
		System.out.println("Coste Total:" +costeTotal);
	}


		
	 }
	 
	 

