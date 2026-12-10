package bibliotecavideojuegos.modelo;

public class Videojuego {
    
    private int id;
    private String titulo;
    private String genero;
    private String estado;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Videojuego(int id, String titulo, String genero, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.estado = estado;
    }

}
