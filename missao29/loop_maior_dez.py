numeros_maiores = []
for i in range(5):
    numero = int (input("Digite o número: "))

    if numero > 10:
        numeros_maiores.append(numero)

        print ("\nQuantidade de números maiores que 10:", len (numeros_maiores))

        if numeros_maiores:
            print ("Números maiores que 10 digitos: ", numeros_maiores)
            print("Soma dos números maiores que 10: ", sum (numeros_maiores))
        else:
            print("Nenhum número maior que 10 foi digitado.")