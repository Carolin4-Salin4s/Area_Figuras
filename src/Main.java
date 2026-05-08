import java.util.Scanner;

public class Main {

    // Método para calcular el área del círculo
    public double calcularAreaCirculo(double radio) {
        double area;
        area = 3.1416 * radio * radio;
        return area;
    }

    // Método para calcular el área del triángulo
    public double calcularAreaTriangulo(double base, double altura) {
        double area;
        area = (base * altura) / 2;
        return area;
    }

    // Método para calcular el área del rectángulo
    public double calcularAreaRectangulo(double base, double altura) {
        double area;
        area = base * altura;
        return area;
    }

    // Método para calcular el área del cuadrado
    public double calcularAreaCuadrado(double lado) {
        double area;
        area = lado * lado;
        return area;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
         Main c = new Main();
        int opcion;

        do {
            // Menú principal
            System.out.println("----------------------------------------");
            System.out.println("------CALCULADORA DE ÁREAS-------");
            System.out.println("1. Área de un círculo");
            System.out.println("2. Área de un triángulo");
            System.out.println("3. Área de un rectángulo");
            System.out.println("4. Área de un cuadrado");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el radio del círculo: ");
                    double radio = entrada.nextDouble();
                    // Llamamos al método correspondiente
                    double areaCirculo = c.calcularAreaCirculo(radio);
                    System.out.println("El área del círculo es:"+areaCirculo);
                    break;

                case 2:
                    System.out.println("Ingresa la base del triángulo: ");
                    double baseTri = entrada.nextDouble();
                    System.out.println("Ingresa la altura del triángulo: ");
                    double alturaTri = entrada.nextDouble();
                    // Llamamos al método correspondiente
                    double areaTriangulo = c.calcularAreaTriangulo(baseTri, alturaTri);
                    System.out.println("El área del triángulo es: "+ areaTriangulo);
                    break;

                case 3:
                    System.out.println("Ingresa la base del rectángulo: ");
                    double baseRec = entrada.nextDouble();
                    System.out.println("Ingresa la altura del rectángulo: ");
                    double alturaRec = entrada.nextDouble();
                    // Llamamos al método correspondiente
                    double areaRectangulo = c.calcularAreaRectangulo(baseRec, alturaRec);
                    System.out.println("El área del rectángulo es: "+ areaRectangulo);
                    break;

                case 4:
                    System.out.println("Ingresa el lado del cuadrado: ");
                    double lado = entrada.nextDouble();
                    // Llamamos al método correspondiente
                    double areaCuadrado = c.calcularAreaCuadrado(lado);
                    System.out.println("El área del cuadrado es: "+ areaCuadrado);
                    break;

                case 5:
                    System.out.println("Programa finalizado. ¡Adiós!");
                    break;

                default:
                    System.out.println("Opción no válida, intenta de nuevo.\n");
            }

        } while (opcion != 5);

    }
}
