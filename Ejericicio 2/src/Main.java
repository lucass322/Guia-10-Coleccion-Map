import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClaseGestora gestor = new ClaseGestora();

        Persona p1 = new Persona("Juan", 111, 20);
        Persona p2 = new Persona("Ana", 222, 30);
        Persona p3 = new Persona("Luis", 333, 25);

        gestor.alta(p1);
        gestor.alta(p2);

        List<Persona> lista = List.of(p3);
        gestor.agregarLista(lista);

        gestor.baja(p2);

        System.out.printf("Ingrese el nuevo nombre: ");
        String nuevoNombre = sc.nextLine();
        System.out.printf("Ingrese el nuevo dni: ");
        int nuevoDni = sc.nextInt();
        sc.nextLine();
        System.out.printf("Ingrese la nueva edad: ");
        int nuevaEdad = sc.nextInt();
        sc.nextLine();

        gestor.modificar(nuevoNombre, nuevoDni, nuevaEdad);

        gestor.mostrarMapa();
    }
}