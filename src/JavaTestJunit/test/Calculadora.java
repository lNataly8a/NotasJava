package JavaTestJunit.test;

public class Calculadora {
    public int suma (int num1, int num2){
        return num1 + num2;
    }
    public int resta(int num1, int num2){
        return num1 - num2;
    }
    public String par(int num){
        boolean numPar = false;
        if (num % 2 == 0){
            numPar = true;
        }
        String res = numPar ? "Es Par" : "Es Impar";
        return res;
    }
    public int factorial(int num){
        int resultado = 1;
        for (int i = 2; i <= num; i++) {
            resultado *= i;
        }
        return resultado;
    }
}
