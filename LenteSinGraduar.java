package ud6.examen.gallego;

public class LenteSinGraduar extends Lente{
private ColorLente color;
	
	public LenteSinGraduar(char lado, ColorLente color) {
		super(lado);
		this.color = color;
	}

	public void dimeTipoLente() {
		System.out.println("Esta lente es una lente sin graduar");
		
	}

	@Override
	public String toString() {
		return "LenteSinGraduar [color=" + color + "]";
	}

}
