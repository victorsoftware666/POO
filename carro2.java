package Po;

public class carro2 {

	public static void main(String[] args) {
		carro carro1 = new carro();
		carro1.setModelo("Nissan 350-z");
		carro1.setVelocidade("210km/h");
		carro1.setMarca("Nissan");
		carro1.setCor("Preto");

		System.out.println("------OBJECT 1 -----");
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getVelocidade());
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getCor());

	}

}
