package atividadePessoa;

public class Produto {

    String nomeProduto;
		
	int codigoProduto;
	
	public String toString() {
		
		String apresentacaoProduto;
		
		apresentacaoProduto = "Produto: " + "\n";
		
		apresentacaoProduto += "nome do produto:" + this.nomeProduto + "\n";
		
		apresentacaoProduto += "Código do produto" + this.codigoProduto;
		
		return apresentacaoProduto;
		
	}
		

	}


