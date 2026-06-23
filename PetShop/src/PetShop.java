public class PetShop {
	public static void main(String[] args) {
		
		AtendivelNoEstetica[] filaEstetica = new AtendivelNoEstetica[1];
		
		filaEstetica[0] = new Cachorro("Jorjão", 5, "Labrador");
		
		for(int i = 0; i < filaEstetica.length; i++) {
			filaEstetica[i].darBanho();
			filaEstetica[i].cortarUnhas();
		}
		
		Animal[] filaAtendimento = new Animal[2];
		filaAtendimento[0] = new Cachorro("Rex", 5, "Pastor Alemão");
		filaAtendimento[1] = new Gato("Mingau", 2);
		
		Cliente dono1 = new Cliente("João Carlos", "(85) 95764-5934");
		Cliente dono2 = new Cliente("Maria Silva", "(67) 99999-1111");
		
		filaAtendimento[0].setDono(dono1);
		filaAtendimento[1].setDono(dono2);
	
		
		for(int i = 0; i < filaAtendimento.length; i++) {
			filaAtendimento[i].emitirSom();
			filaAtendimento[i].exibirDados();
		}
		
		filaAtendimento[0].setIdade(-3);
		
		
		System.out.println("\nTotal de animais na clínica: " + Animal.totalAnimais);
	}
}
