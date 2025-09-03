package ClasseAbstrata;

public class Objeto {

	public static void main(String[] args) {
		Carros ferrari = new Carros("000000", "F1", "Vermelho", 2023);
		ferrari.ligar();
		ferrari.acelerar();
		ferrari.virar();
		ferrari.frear();
		System.out.println("--------------------------");
		Onibus marcopolo = new Onibus("11111", "XB1", "Prata", 2020);
		marcopolo.ligar();
		marcopolo.acelerar();
		marcopolo.virar();
		marcopolo.frear();
	}

}
