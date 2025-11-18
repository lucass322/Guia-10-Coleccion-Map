import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ClaseEjecutable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese el sexo: ");
        String sexo = sc.nextLine();

        System.out.print("Ingrese el peso (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Ingrese la altura (m): ");
        double altura = sc.nextDouble();

        sc.nextLine(); // limpiar buffer final

        Persona p1 = new Persona(nombre, edad, sexo, peso, altura);
        Persona p2 = new Persona(nombre, edad, sexo);
        Persona p3 = new Persona();

        p3.setNombre(nombre);
        p3.setEdad(edad);
        p3.setSexo(sexo);
        p3.setPeso(peso);
        p3.setAltura(altura);

        Map<String, Persona> mapaPersonas = new HashMap<>();

        mapaPersonas.put(p1.getDni(), p1);
        mapaPersonas.put(p2.getDni(), p2);
        mapaPersonas.put(p3.getDni(), p3);

        p1.calcularIMC(peso, altura);
        p2.calcularIMC(peso, altura);
        p3.calcularIMC(peso, altura);

        for (Map.Entry<String, Persona> entry : mapaPersonas.entrySet()) {
            System.out.println("Clave: " + entry.getKey() + ", Valor: "+entry.getValue());
        }
    }
}



