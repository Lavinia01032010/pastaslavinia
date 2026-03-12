texto = input("Digite um texto: ")

maiusculas = 0
minusculas = 0

for letra in texto:
    if letra.isupper():
        maiusculas += 1
    elif letra.islower():
        minusculas += 1

        print(f"Número de letras maiusculas: {maiusculas}")
        print(f"Numero de letras minusculas: {minusculas}")