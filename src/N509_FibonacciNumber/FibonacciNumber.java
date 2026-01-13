package N509_FibonacciNumber;

public class FibonacciNumber {
    public int fibonacciNumber (int n){
        int previo = 0, resultado = 1;
        if(n == 0) return previo;
        if(n == 1) return resultado;
        for (int i = 2; i <= n; i++){
            int temp = previo + resultado;
            previo = resultado;
            resultado = temp;
        }
        return resultado;
    }
}
