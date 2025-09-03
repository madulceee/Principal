package ClasseAbst;

import ClasseAbstrata.Carros;

public class Objeto {

	public static void main(String[] args) {
		Lobo ObjetoLobo = new Lobo("Mio", "macho", "husky");
		
		System.out.println("Lobo");
		ObjetoLobo.dormir();
		ObjetoLobo.caminhar();
		ObjetoLobo.correr();
		ObjetoLobo.emitirSom();
		
		Leao ObjetoLeao = new Leao("Leo","macho","asiatico" );
		
		System.out.println("Leao");
		ObjetoLeao.dormir();
		ObjetoLeao.caminhar();
		ObjetoLeao.correr();
		ObjetoLeao.emitirSom();
		
		Tigre ObjetoTigre = new Tigre("Max", "Femea", "tigris");
		
		System.out.println("Tigre");
		ObjetoTigre.dormir();
		ObjetoTigre.caminhar();		
		ObjetoTigre.correr();
		ObjetoTigre.emitirSom();
		
		Cachorro ObjetoCachorro = new Cachorro("Star", "Femea", "Vira-lata");
		
		System.out.println("Cachorro");
		ObjetoCachorro.dormir();
		ObjetoCachorro.caminhar();		
		ObjetoCachorro.correr();
		ObjetoCachorro.emitirSom();
		
		Gato ObjetoGato = new Gato("Dora", "Femea", "Vira-lata");
		
		System.out.println("Gato");
		ObjetoGato.dormir();
		ObjetoGato.caminhar();		
		ObjetoGato.correr();
		ObjetoGato.emitirSom();



	}

}
