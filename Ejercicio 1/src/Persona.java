public class Persona {
    private String nombre = "";
    private int edad;
    private String dni;
    private String sexo = "Masculino";
    private static final String hombre= "H";
    private static final String mujer = "M";
    private double peso = 0.0;
    private double altura = 0.0;
    public static final int PESO_BAJO = -1;
    public static final int PESO_IDEAL = 0;
    public static final int SOBREPESO = 1;


    public Persona(){}

    public Persona(String nombre, int edad, String sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        comprobarSexo(sexo);
        generaDNI();
    }

    public Persona(String nombre, int edad, String sexo, double peso, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.peso = peso;
        this.altura = altura;
        comprobarSexo(sexo);
        generaDNI();
    }



    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDni() {
        return dni;
    }


    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }


    public int calcularIMC (double peso, double altura){
        double imc = peso / Math.pow(altura, 2);

        if (imc < 20) {
            return PESO_BAJO;
        } else if (imc <= 25) {  // entre 20 y 25 incluidos
            return PESO_IDEAL;
        } else {
            return SOBREPESO;
        }
    }
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    private void comprobarSexo(String sexo) {
        if ((sexo == hombre) || (sexo == mujer)) {
            this.sexo = sexo;
        } else {
            this.sexo = hombre;
        }
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", dni='" + dni + '\'' +
                ", sexo='" + sexo + '\'' +
                ", peso=" + peso +
                ", altura=" + altura +
                '}';
    }

    private void generaDNI() {
        int numero = generarNumero8Cifras();
        char letra = calcularLetraDNI(numero);
        this.dni = numero + String.valueOf(letra);
    }

    private int generarNumero8Cifras() {

        return (int)(Math.random() * 90000000) + 10000000;
    }

    private char calcularLetraDNI(int numero) {
        char[] letras = {
                'T','R','W','A','G','M','Y','F','P','D','X','B',
                'N','J','Z','S','Q','V','H','L','C','K','E'
        };

        return letras[numero % 23];
    }
}

