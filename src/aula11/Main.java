package aula11;

public class Main {

	public static void main(String[] args) {
		
		Carro carro = new Carro();
		Moto moto = new Moto();
		
		
		
		carro.setPlaca("ABC0D12");
		carro.setCor("Preto");
		carro.setModelo("Creta");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:20");
		carro.calcularPreco(3); // ficou estacionado 3 horas
	
		moto.setPlaca("ZAV123R");
		moto.setCor("Vermelho");
		moto.setModelo("Honda FAN 160");
		moto.setHorarioEntrada("20:10");
		moto.calcularPreco(3); // ficou estacionado 3 horas
	}
	
	
		
}
