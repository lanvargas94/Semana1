import random
import time


class DatabaseConnection:
    def __init__(self):
        print("Abriendo conexión a PostgreSQL en puerto 5432...")
        time.sleep(0.5)
        numero = random.randint(1, 1000)
        print(f"¡Conexión #{numero} establecida con éxito!")

    def guardar_pedido(self, pedido: str) -> None:
        print(f"Guardando {pedido}...")


class SistemaLogistica:
    @staticmethod
    def main() -> None:
        for i in range(1, 6):
            pedido = f"Pedido de Cliente #{i}"
            conexion = DatabaseConnection()
            conexion.guardar_pedido(pedido)


if __name__ == "__main__":
    SistemaLogistica.main()

