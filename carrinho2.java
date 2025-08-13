package Po;

public class carrinho2 {

	public static void main(String[] args) {
		carrinho carrinho = new carrinho();

		carrinho.setMarca("TES");
		carrinho.setPortas("2");
		carrinho.setCor("Chumbo");
		carrinho.setAltura("1,20metros");
		carrinho.setFuncao("ArmazenarNotebooks");

		System.out.println("------OBJECT 1 -----");
		System.out.println(carrinho.getMarca());
		System.out.println(carrinho.getPortas());
		System.out.println(carrinho.getCor());
		System.out.println(carrinho.getAltura());
		System.out.println(carrinho.getFuncao());

	}

}
