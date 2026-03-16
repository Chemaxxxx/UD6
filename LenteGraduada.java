package ud6.examen.gallego;


public class LenteGraduada extends Lente {
	private TipoProblema problema;
	private double gradoCorrecion;
	public LenteGraduada(char lado, TipoProblema problema, double gradoCorrecion) {
		super(lado);
		this.problema = problema;
		this.gradoCorrecion = gradoCorrecion;
	}
	public void dimeTipoLente() {
		System.out.println("Esta lente es una lente graduada");
		
	}
	@Override
	public String toString() {
		return "LenteGraduada [problema=" + problema + ", gradoCorrecion=" + gradoCorrecion + "]";
	}

}
