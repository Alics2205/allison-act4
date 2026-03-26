package Act5_maye;

public class Main {

	public static void main(String[] args) {

		// TODO Auto-generated constructor stub
		Libro Libro1 = new Libro("jarry Potter", "Rowling", 111, 5);
		Libro1.setTitulo("Harry Potter");

		Libro Libro2 = new Libro();

		Libro2.setTitulo("Don Quijote");
		Libro2.setAutor("Cervantes");
		Libro2.setIsbn(222);
		Libro2.setEjemplares(3);

		Libro Libro3 = new Libro();

		Libro3.setTitulo("1984");
		Libro3.setAutor("Orwell");
		Libro3.setIsbn(333);
		Libro3.setEjemplares(6);

		Libro Libro4 = new Libro();

		Libro4.setTitulo("It");
		Libro4.setAutor("Stephen King");
		Libro4.setIsbn(444);
		Libro4.setEjemplares(2);

		Libro Libro5 = new Libro();

		Libro5.setTitulo("Dune");
		Libro5.setAutor("Frank Herbert");
		Libro5.setIsbn(555);
		Libro5.setEjemplares(2);

		Libro Libro6 = new Libro();

		Libro5.setTitulo("Dune");
		Libro5.setAutor("Frank Herbert");
		Libro5.setIsbn(666);
		Libro5.setEjemplares(7);

		Libro Libro7 = new Libro();

		Libro6.setTitulo("Dracula");
		Libro6.setAutor("Bram Stoker");
		Libro6.setIsbn(777);
		Libro6.setEjemplares(3);

		Libro1.prestamo();
		Libro2.prestamo();
		Libro3.devolucion();
		Libro4.prestamo();

		Libro1.mostrarDatos();
		Libro2.mostrarDatos();
		Libro3.mostrarDatos();
		Libro4.mostrarDatos();
		Libro5.mostrarDatos();

	}

}
