package atividadePessoa;

public class RegistroGeral {

		
		int numeroRG;
		
		int sufixo;
		
		public String toString() {
			
			String apresentacaoRG;
			
			apresentacaoRG = "Registro geral: " + this.numeroRG + "-" + this.sufixo;
			
			return apresentacaoRG;
		
		}

	}