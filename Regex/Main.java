package Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


    public class Main {

    public static void main(String[] args) {

        String text = "Biz.Eric";
        
        Pattern pattern = Pattern.compile("Eric|Biz");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()){
            System.out.println("Match:" + matcher.group());
        }


    }
    
}

