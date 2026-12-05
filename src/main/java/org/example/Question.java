package org.example;

public class Question {
    private int a,b,c;
    private Operator op1,op2;
    private int midResult;   //中间结果 a op1 b
    private int finalResult;//最终结果 midResult op2 c
    private String expr;

    public Question(int a, int b, int c, Operator op1, Operator op2, int midResult, int finalResult) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.op1 = op1;
        this.op2 = op2;
        this.midResult = midResult;
        this.finalResult = finalResult;
        this.expr = a + getOpStr(op1) + b + getOpStr(op2) + c + "=" + finalResult;
    }

    //获取运算符符号
    private String getOpStr(Operator op){
        if(op instanceof Add) return "+";
        if(op instanceof Sub) return "-";
        if(op instanceof Mul) return "*";
        if(op instanceof Div) return "÷";
        return "";
    }

    public String getExpr() {
        return expr;
    }
}
