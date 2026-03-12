print("Menu de Classificação:\nNota >=8: Ótima\nNota >= 6: Bom\nNota >= 4: Regular
      nota = float (input ("Informe a nota que você quer dar para o atendimento da loja: "))
      if nota < 0 or nota > 10:
      print ("A nota digitada é inválida ou está fora do intervalo permitido!")
      elif nota >= 8:
      print ("Você classificou como ótimo!")