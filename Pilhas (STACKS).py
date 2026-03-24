class HanoiFrame:
    def __init__(self, n, origem, destino, auxiliar):
        self.n = n
        self.origem = origem
        self.destino = destino
        self.auxiliar = auxiliar
        self.estado = 0


def hanoi_iterativo(n, origem, destino, auxiliar):
    pilha = []
    contador = 0

    pilha.append(HanoiFrame(n, origem, destino, auxiliar))

    while pilha:
        atual = pilha[-1]

        if atual.n == 1:
            print(f"Mover disco 1 de {atual.origem} para {atual.destino}")
            contador += 1
            pilha.pop()

        elif atual.estado == 0:
            atual.estado = 1
            pilha.append(HanoiFrame(atual.n - 1, atual.origem, atual.auxiliar, atual.destino))

        elif atual.estado == 1:
            print(f"Mover disco {atual.n} de {atual.origem} para {atual.destino}")
            contador += 1
            atual.estado = 2
            pilha.append(HanoiFrame(atual.n - 1, atual.auxiliar, atual.destino, atual.origem))

        else:
            pilha.pop()

    return contador


def main():
    try:
        num_disco = int(input("Informe o número de discos: "))
        
        if num_disco <= 0:
            print("Digite um número maior que zero.")
            return

        movimentos = hanoi_iterativo(num_disco, 'A', 'C', 'B')
        print(f"\nQuantidade de movimentos: {movimentos}")

    except ValueError:
        print("Erro: digite apenas números inteiros.")


if __name__ == "__main__":
    main()