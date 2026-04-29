package seccion_2.pregunta_2d.codigo;

public class Libro {

    private final String isbn;

    private final String titulo;

    private final String autor;

    private final boolean disponible;

    public Libro(String isbn, String titulo) {

        this(isbn, titulo, null, true);

    }

    public Libro(String isbn, String titulo, boolean disponible) {

        this(isbn, titulo, null, disponible);

    }

    public Libro(String isbn, String titulo, String autor, boolean disponible) {

        this.isbn = isbn;

        this.titulo = titulo;

        this.autor = autor;

        this.disponible = disponible;

    }

    public String getIsbn() {

        return isbn;

    }

    public String getTitulo() {

        return titulo;

    }

    public String getAutor() {

        return autor;

    }

    public boolean isDisponible() {

        return disponible;

    }

}
