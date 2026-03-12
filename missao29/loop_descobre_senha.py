senha_correta = "senha321"

while True:
    tentativa = input("Digite a senha ")
    if tentativa == senha_correta:
        print("Acesso permitido.")
    else:
        print("Senha incorreta. Tente novamente!")