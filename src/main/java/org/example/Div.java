package org.example;

public class Div extends Operator{
    @Override
    public int calculate(int a, int b) {
        if(b == 0){
            throw new ArithmeticException("除数不能为0");
        }
        if(a % b != 0){
            throw new ArithmeticException("除法需要整除");
        }
        return a / b;
    }
}
