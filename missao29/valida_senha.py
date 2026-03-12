senha = input("Digite a senha: ")

    for char in senha:
        if char.isupper():
            tem_maiuscula = True
        elif char.islower():
            tem_minuscula = True
        elif char in string.pontuacao:
            tem_especial = True

            return tem_maiuscula, tem_minuscula, tem_numero, tem_especial

        if senha_valida:
            print("Senha válida")
        else:
            print ("Senha inválida")