package org.example.calculadora;

public class Calculadora {
    public int somar(int num1, int num2){
        return num1 + num2;
    }

    public int subtrair(int num1, int num2){
        return num1 - num2;
    }

    public int multiplicar(int num1, int num2){
        return num1 * num2;
    }

    public int dividir(int num1, int num2){
        return num1 / num2;
    }

    public int fatorial(int num){
        if (num< 2){
            return num;
        }

        return num * fatorial(num -1);
    }
}
