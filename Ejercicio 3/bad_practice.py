class Usuario:
    def __init__(self, nombre, apellido, email, telefono, direccion, edad, es_admin, es_activo, genero):
        self.nombre = nombre
        self.apellido = apellido
        self.email = email
        self.telefono = telefono
        self.direccion = direccion
        self.edad = edad
        self.es_admin = es_admin
        self.es_activo = es_activo
        self.genero = genero

    def __repr__(self):
        return (
            "Usuario("
            f"nombre={self.nombre!r}, "
            f"apellido={self.apellido!r}, "
            f"email={self.email!r}, "
            f"telefono={self.telefono!r}, "
            f"direccion={self.direccion!r}, "
            f"edad={self.edad!r}, "
            f"es_admin={self.es_admin!r}, "
            f"es_activo={self.es_activo!r}, "
            f"genero={self.genero!r})"
        )


def main():
    u1 = Usuario("Juan", None, "juan@email.com", None, None, 30, True, False, None)
    u2 = Usuario(None, "Perez", "perez@email.com", "555-1111", None, None, False, True, "M")
    u3 = Usuario("Ana", "Lopez", None, None, "Calle 123", 25, True, True, None)

    print(u1)
    print(u2)
    print(u3)


if __name__ == "__main__":
    main()

