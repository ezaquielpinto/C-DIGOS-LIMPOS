from collections import deque


class Processo:
    def __init__(self, nome, tempo):
        self.nome = nome
        self.tempo = tempo


def main():
    fila = deque()

    # Inserindo processos
    fila.append(Processo("p1", 10))
    fila.append(Processo("p2", 5))
    fila.append(Processo("p3", 8))

    quantum = 4

    while fila:
        p = fila.popleft()
        print(f"Executando {p.nome}")

        if p.tempo <= quantum:
            print(f"{p.nome} finalizado")
        else:
            p.tempo -= quantum
            print(f"{p.nome} restante: {p.tempo}")
            fila.append(p)

        print("=====:::::::::::::::::::::::::::::::::=====")

    print("Todos os processos foram executados")


if __name__ == "__main__":
    main()