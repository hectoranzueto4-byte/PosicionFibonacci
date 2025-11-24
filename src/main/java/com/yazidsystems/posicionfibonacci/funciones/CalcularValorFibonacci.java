package com.yazidsystems.posicionfibonacci.funciones;

public class CalcularValorFibonacci {

    public int FibonacciRecursivo(int n) {

        //CASO BASE, si es cero devuelve un cero
        //Puedes poner n&lt;=0 tamvien para incluir negativos
        if (n == 0) {
            return 0;
            //CASO BASE, si es 1 devuelve un 1
        } else if (n == 1) {
            return 1;
        } else {
            //Hago la suma
            return FibonacciRecursivo(n - 1) + FibonacciRecursivo(n - 2);
        }

    }
}
