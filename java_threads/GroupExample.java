import java.util.regex.*;

public class GroupExample {
    public static void main(String[] args) {

        Pattern p = Pattern.compile("(Java)");

        Matcher m = p.matcher("I am learning Java");

        if (m.find()) {
            System.out.println("Matched: " + m.group(1));
        }
    }
}

