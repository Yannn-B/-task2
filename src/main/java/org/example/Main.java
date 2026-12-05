package org.example;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== 四则运算出题程序 =====");
        int num = 0;
        //输入校验，健壮性
        while(true){
            System.out.print("请输入要生成的题目数量：");
            try{
                num = Integer.parseInt(sc.nextLine());
                if(num > 0){
                    break;
                }else{
                    System.out.println("数量必须大于0，请重新输入！");
                }
            }catch (NumberFormatException e){
                System.out.println("输入不是有效数字，请重新输入！");
            }
        }
        QuestionGenerator generator = new QuestionGenerator();
        List<Question> questions = generator.generate(num);
        //控制台打印，每行5题
        System.out.println("\n生成题目：");
        for(int i=0;i<questions.size();i++){
            System.out.print(questions.get(i).getExpr() + "\t");
            if((i+1)%5 ==0){
                System.out.println();
            }
        }
        //导出csv
        CsvWriter.writeToCsv(questions,"exercise.csv",5);
        System.out.println("\n✅ 题目已保存到 exercise.csv");
    }
}
