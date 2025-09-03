package JavaHerenciaYPoo.TallerJavaHerencias;

abstract class Empleado {
    protected String nombre;
    protected int codigo;
    protected String tipo; // A sueldo fijo o Por horas

    public Empleado(String nombre, int codigo, String tipo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.tipo = tipo;
    }

    //Metodos para atributos
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    //Metodo principal (Abstracto), para despues sobreescribir en las otras clases
    public abstract double calcularSalario();
}
