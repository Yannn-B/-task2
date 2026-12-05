package org.example;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class CsvWriter {
    public static void writeToCsv(List<Question> questionList, String filePath, int colNum){
        try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))){
            for(int i=0;i<questionList.size();i++){
                bw.write(questionList.get(i).getExpr());
                //每5个换行
                if((i+1) % colNum == 0){
                    bw.newLine();
                }else{
                    bw.write(",");
                }
            }
            bw.flush();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
