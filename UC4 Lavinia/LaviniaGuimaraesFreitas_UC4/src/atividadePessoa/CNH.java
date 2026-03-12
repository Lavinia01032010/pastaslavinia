package atividadePessoa;

public class CNH {

int numero;
String estado;

public String toString() {
	
	String apresentacaoCNH;
	apresentacaoCNH = "Carteira Nacional de Habilitação - CNH" + "\n";
	apresentacaoCNH += "número: " + this.numero + "\n";
	apresentacaoCNH += "estado: " + this.estado;
	
	return apresentacaoCNH;
}
	}