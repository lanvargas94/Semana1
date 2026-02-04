public class Usuario {
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String direccion;
    private final Integer edad;
    private final Boolean esAdmin;
    private final Boolean esActivo;
    private final String genero;

    public Usuario(
            String nombre,
            String apellido,
            String email,
            String telefono,
            String direccion,
            Integer edad,
            Boolean esAdmin,
            Boolean esActivo,
            String genero
    ) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.edad = edad;
        this.esAdmin = esAdmin;
        this.esActivo = esActivo;
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                ", edad=" + edad +
                ", esAdmin=" + esAdmin +
                ", esActivo=" + esActivo +
                ", genero='" + genero + '\'' +
                '}';
    }
}

