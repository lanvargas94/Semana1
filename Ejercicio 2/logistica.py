class Logistica:
    def planear_entrega(self, tipo_transporte):
        if tipo_transporte is not None:
            if tipo_transporte == "camion":
                camion = Camion()
                camion.entrega()
            else:
                if tipo_transporte == "barco":
                    barco = Barco()
                    barco.entrega()
                else:
                    if tipo_transporte == "bicicleta":
                        bicicleta = Bicicleta()
                        bicicleta.entrega()
                    else:
                        print(f"Tipo no soportado: {tipo_transporte}")
        else:
            print("Tipo no soportado: None")


class Camion:
    def entrega(self):
        print("Entrega en camion")


class Barco:
    def entrega(self):
        print("Entrega en barco")


class Bicicleta:
    def entrega(self):
        print("Entrega en bicicleta")


if __name__ == "__main__":
    logistica = Logistica()
    logistica.planear_entrega("camion")
    logistica.planear_entrega("barco")
    logistica.planear_entrega("bicicleta")
    logistica.planear_entrega("avion")
