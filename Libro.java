package Act5_maye;

public class Libro {

	String titulo;
	String autor;
	int Isbn = 100;
	int ejemplares = 15000;

	public Libro() {

	}

	public Libro(String titulo, String autor, int isbn, int ejemplares) {

		this.titulo = titulo;
		this.autor = autor;
		Isbn = isbn;
		this.ejemplares = ejemplares;
	}

	public Libro(Libro l) {

		this.titulo = l.titulo;
		this.autor = l.autor;
		Isbn = l.Isbn;
		this.ejemplares = l.ejemplares;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
	


	public int getIsbn() {
		return Isbn;
	}

	public void setIsbn(int isbn) {
		Isbn = isbn;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	public boolean prestamo() {
		if (ejemplares > 0) {
			ejemplares--;
			System.out.println("prestamo exitoso");
			return true;
		} else {
			System.out.println("No hay suficientes ejemplares");
			return false;

		}
	}

	public boolean devolucion() {

		ejemplares = ejemplares += 1;
		
		System.out.println("devolucion exitosa");
		return true;
	}




	
	
	public String toString() {
		return "Libro [titulo=" + titulo + ", autor=" + autor + ", Isbn=" + Isbn + ", ejemplares=" + ejemplares + "]";
	}

	public void mostrarDatos() {
		System.out.println(toString());
		
	}
	
	

	}
