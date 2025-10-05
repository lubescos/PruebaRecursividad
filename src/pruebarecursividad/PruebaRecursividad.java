package pruebarecursividad;

public class PruebaRecursividad {

	public static int factorial(int n) {
        if (n == 0) { // caso base
            return 1;
        } else { // llamada recursiva
            return n * factorial(n - 1);
        }
    }
	
	public static void main(String[] args) {
		int num = 5;

        System.out.println("Factorial de " + num + " = " + factorial(num));
        
    }
}

