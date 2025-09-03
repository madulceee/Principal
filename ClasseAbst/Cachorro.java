package ClasseAbst;

public class Cachorro extends Animal {
	public Cachorro(String nome, String sexo, String raca) {
		super(nome, sexo, raca);
	}

	@Override
	public void dormir() {
		System.out.println("O animal está dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("O animal está caminhandp");
	}

	@Override
	public void correr() {
		System.out.println("O animal está correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("O animal está emitindo som");
	}

}



