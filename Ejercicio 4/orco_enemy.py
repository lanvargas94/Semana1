import time


class OrcoEnemy:
    def __init__(self) -> None:
        print("Cargando modelo 3D del Orco...")
        print("Cargando texturas...")
        print("Cargando IA...")
        time.sleep(1)


def main() -> None:
    for _ in range(3):
        OrcoEnemy()


if __name__ == "__main__":
    main()
