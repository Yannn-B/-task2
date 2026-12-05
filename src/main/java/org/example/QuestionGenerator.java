package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuestionGenerator {
    private final Random random = new Random();
    private final Operator[] ops = {new Add(),new Sub(),new Mul(),new Div()};

    public List<Question> generate(int count){
        List<Question> list = new ArrayList<>();
        while(list.size() < count){
            //1.随机三个数 1~99
            int a = random.nextInt(99)+1;
            int b = random.nextInt(99)+1;
            int c = random.nextInt(99)+1;
            //2.随机两个运算符
            Operator op1 = ops[random.nextInt(4)];
            Operator op2 = ops[random.nextInt(4)];
            try{
                int mid = op1.calculate(a,b);
                //校验中间结果 0<mid<100
                if(mid <=0 || mid >=100) continue;
                int ans = op2.calculate(mid,c);
                //校验最终结果
                if(ans <=0 || ans >=100) continue;
                //合法，加入题目
                list.add(new Question(a,b,c,op1,op2,mid,ans));
            }catch (ArithmeticException e){
                //除法非法，直接跳过
            }
        }
        return list;
    }
}
