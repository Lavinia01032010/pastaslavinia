print("MENU DE OPÇÕES")
print("1 ⭢ Segunda\n2 ⭢ Terça\n3 ⭢ Quarta\n4 ⭢ Quinta\n5 ⭢ Sexta\n6 ou 7 ⭢ Fim de semana\n")
opcao = input("Informe a opção desejada: ")

match (opcao):
    case "1":
        print("Segunda-feira")
    case "2":
        print("Terça-feira")
    case "3":
        print("Quarta-feira")
    case "4":
        print("Quinta-feira")
    case "5":
        print("Sexta-feira")
    case "6" | "7":
        print("Final de semana")
    case _:
        print("Dia inválido")
