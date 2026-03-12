package laviniaGuimaraesFreitas;

public class LaviniaGuimaraesFreitasUC3 {

	public static void main(String[] args) {

		// Mensagem para exibir o menu para o usuário final

		String mensagemMenu;

		// Variável para guardar a opção informada pelo usuário
		char opcao;
		String nomeTematica, caracteristica1, caracteristica2, caracteristica3, exemploFuncionalidadeAplicacao1,
				exemploFuncionalidadeAplicacao2;

		mensagemMenu = "######################################################################" + "\n";
		mensagemMenu += "Nome: Lavinia Guimarães Freitas;" + "\n";
		mensagemMenu += "Curso técnico em Desenvolvimento de Sistemas;" + "\n";
		mensagemMenu += "Disciplina: UC3 - Desenvolver Algoritmo;" + "\n";
		mensagemMenu = "######################################################################" + "\n";

		// Inicialização da variavel mensagemMenu com o conteúdo do menu a ser exibido
		// pelo usuário

		mensagemMenu = "Digite I/i para Informática Aplicada;" + "\n";
		mensagemMenu += "Digite U/u para UC3 - Desenvolver Algoritmo;" + "\n";
		mensagemMenu += "Digite T/t para Tecnologias do Enem.";

		// Exibição do menu para o usuário
		System.out.println(mensagemMenu);

		// Instrução de atribuição para receber a opção escolhida pelo usuário
		opcao = Keyboard.readChar();
		caracteristica1 = "";
		caracteristica2 = "";
		caracteristica3 = "";
		exemploFuncionalidadeAplicacao1 = "";
		exemploFuncionalidadeAplicacao2 = "";

		// Estrutura de controle de seleção (if)
		if ((opcao == 'I') || (opcao == 'i')) {

			// Digite T/t para Protocolos de Comunicação: TCP\\IP; "
			// Digite N/n para apresentar o link do trabalho desenvolvido com o professor
			// Vitor;

			mensagemMenu = "Digite O//o para conteúdo Teste Unitário;" + "\r\n";
			
			mensagemMenu += "Digite 	N//n para apresentar o link do trabalho desenvolvido com o professor Vitor;"
					+ "\r\n";
			System.out.println(mensagemMenu);
			
			opcao = Keyboard.readChar();

			if ((opcao == 'N') || (opcao == 'n')) {
				nomeTematica = "Não fiz";
				caracteristica1 = "O usuário poderá abrir a URL para exibir o conteúdo da página que foi realizado";
				caracteristica2 = "Não se aplica";
				caracteristica3 = "Não fiz";
				exemploFuncionalidadeAplicacao1 = "Não fiz";
				exemploFuncionalidadeAplicacao2 = "Não fiz. \r\n" + "";
				System.out.println("Nome da temática:" + nomeTematica + "\n");
				System.out.println("Característica 1:" + caracteristica1 + "\n");
				System.out.println("Característica 2:" + caracteristica2 + "\n");
				System.out.println("Característica 3:" + caracteristica3 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 1" + exemploFuncionalidadeAplicacao1 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 2 " + exemploFuncionalidadeAplicacao2 + "\n");
			}

			if ((opcao == 'O') || (opcao == 'o')) {

				nomeTematica = "Teste Unitário";
				caracteristica1 = "Automatizado";
				caracteristica2 = "Isolado";
				caracteristica3 = "Precoce";
				exemploFuncionalidadeAplicacao1 = "Frameworks";
				exemploFuncionalidadeAplicacao2 = "Mocking. \r\n" + "";
				System.out.println("Nome da temática:" + nomeTematica + "\n");
				System.out.println("Característica 1:" + caracteristica1 + "\n");
				System.out.println("Característica 2:" + caracteristica2 + "\n");
				System.out.println("Característica 3:" + caracteristica3 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 1" + exemploFuncionalidadeAplicacao1 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 2 " + exemploFuncionalidadeAplicacao2 + "\n");

			}

			
			caracteristica1 = "";
			caracteristica2 = "";
			caracteristica3 = "";
			exemploFuncionalidadeAplicacao1 = "";
			exemploFuncionalidadeAplicacao2 = "";

		}

		if ((opcao == 'U') || (opcao == 'u')) {

	
	mensagemMenu = "Digite P//p para Programa de computador;" + "\r\n";
			
			mensagemMenu += "Digite A//a para Ataques Cibernéticos;"
					+ "\r\n";
			System.out.println(mensagemMenu);
			opcao = Keyboard.readChar();
			
			
			
			if ((opcao == 'P') || (opcao == 'p')) {

			nomeTematica = "Programa de computador";

			caracteristica1 = "Linguagem de computador";
			caracteristica2 = "Sequência de instruções";
			caracteristica3 = "Depêndencia ou independência de hardware";

			exemploFuncionalidadeAplicacao1 = "Realizar tarefas específicas";
			exemploFuncionalidadeAplicacao2 = "Rodar jogos, editar vídeos, etc. \r\n" + "";

			System.out.println("Nome da temática:" + nomeTematica + "\n");
			System.out.println("Característica 1:" + caracteristica1 + "\n");
			System.out.println("Característica 2:" + caracteristica2 + "\n");
			System.out.println("Característica 3:" + caracteristica3 + "\n");
			System.out.println("Exemplo/funcionalidade/aplicação 1" + exemploFuncionalidadeAplicacao1 + "\n");
			System.out.println("Exemplo/funcionalidade/aplicação 2 " + exemploFuncionalidadeAplicacao2 + "\n");

			}
			
			if ((opcao == 'A') || (opcao == 'a')) {

				nomeTematica = "Ataques Cibernéticos";

				caracteristica1 = "Busca por informações confidenciais ou financeiras"
						+ "";
				caracteristica2 = "Exploração de vulnerabilidades técnicas e humanas";
				caracteristica3 = "Danos, roubo de identidade e exploração de dados ";

				exemploFuncionalidadeAplicacao1 = "Malware";
				exemploFuncionalidadeAplicacao2 = "Phishing. \r\n" + "";

				System.out.println("Nome da temática:" + nomeTematica + "\n");
				System.out.println("Característica 1:" + caracteristica1 + "\n");
				System.out.println("Característica 2:" + caracteristica2 + "\n");
				System.out.println("Característica 3:" + caracteristica3 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 1" + exemploFuncionalidadeAplicacao1 + "\n");
				System.out.println("Exemplo/funcionalidade/aplicação 2 " + exemploFuncionalidadeAplicacao2 + "\n");
			
			}
		}

		
		if ((opcao == 'T') || (opcao == 't')) {

			nomeTematica = "Mudança linguística\r\n"

					+ "Além da Revolução da Informação\r\n"
					+ "O impacto da Revolução da Informação está apenas começando. Mas a força motriz desse impacto não é a informática, a inteligência artificial, o efeito dos computadores sobre a tomada de decisões ou a elaboração de políticas ou de estratégias. É algo que praticamente ninguém previu, nem mesmo se falava há 10 ou 15 anos: o comércio eletrônico — o aparecimento explosivo da internet como um canal importante, talvez principal, de distribuição mundial de produtos, serviços e, surpreendentemente, de empregos de nível gerencial. Essa nova realidade está modificando profundamente economias, mercados e estruturas setoriais, os produtos e serviços e seu fluxo, a segmentação, os valores e o comportamento dos consumidores, o mercado de trabalho. \r\n"
					+ "-+O impacto, porém, pode ser ainda maior nas sociedades e nas políticas empresariais e, acima de tudo, na maneira como encaramos o mundo e nós mesmos dentro dele. O impacto psicológico da Revolução da Informação, como o da Revolução Industrial, foi enorme. Talvez tenha sido mais forte na maneira como as crianças aprendem. Já aos 4 anos (e às vezes até antes), as crianças desenvolvem habilidades de computação, logo ultrapassando seus pais. Os computadores são seus brinquedos e suas ferramentas de aprendizado. Daqui a 50 anos, talvez concluamos que não houve nenhuma crise educacional no mundo — apenas ocorreu uma incongruência crescente entre a maneira como as escolas do século XX ensinavam e a maneira como as crianças do fim do século XX aprendiam\r\n"
					+ "O artigo apresenta uma reflexão sobre a Revolução da Informação, que, assim como a Revolução Industrial, provocou impactos significativos nas sociedades contemporâneas. Ao tratar da Revolução da Informação, o autor enfatiza que\r\n"
					+ "\r\n" + "A) o comércio eletrônico é um dos canais mais importantes dessa revolução.\r\n"
					+ "B) o computador desenvolve na criança uma inteligência maior que a dos pais.\r\n"
					+ "C) o aumento no número de empregos via internet é uma realidade atualmente.\r\n"
					+ "D) o colapso educacional é fruto de uma incongruência no ensino do século XX.\r\n"
					+ "E) o advento da Revolução da Informação causará impactos nos próximos 50 anos.\r\n" + "\r\n"
					+ "\r\n" + "\r\n" + "";

			caracteristica1 = "Comércio";
			caracteristica2 = "Revolução";
			caracteristica3 = "Partes importantes";

			exemploFuncionalidadeAplicacao1 = "Explicar como a revolução da informação provocou impactos nas sociedades";
			exemploFuncionalidadeAplicacao2 = " Explicar como a revolução industrial e a revolução da informação podem ser “comparadas” (ter o mesmo impacto) \r\n"
					+ "";

			System.out.println("Nome da temática:" + nomeTematica + "\n");
			System.out.println("Característica 1:" + caracteristica1 + "\n");
			System.out.println("Característica 2:" + caracteristica2 + "\n");
			System.out.println("Característica 3:" + caracteristica3 + "\n");
			System.out.println("Exemplo/funcionalidade/aplicação 1" + exemploFuncionalidadeAplicacao1 + "\n");
			System.out.println("Exemplo/funcionalidade/aplicação 2 " + exemploFuncionalidadeAplicacao2 + "\n");
		}

	}
}