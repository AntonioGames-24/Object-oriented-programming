public class Clase {
    public static int suma(int a, int b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        java.util.Scanner Scanner = new java.util.Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int a = Scanner.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int b = Scanner.nextInt();
        int resultado = suma(a, b);
        System.out.println("La suma es: " + resultado);
    }
}