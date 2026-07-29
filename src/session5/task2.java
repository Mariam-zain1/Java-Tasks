package session5;

import java.util.Arrays;

public class task2 {
    public static void main(String[] args) {
        String text = "Java is FUN and Java is powerful";
        text = text.trim();
        text = text.toLowerCase();
        System.out.println(text.contains("java"));
        text = text.replace("java", "python");
        System.out.println(text);
        String[] words = text.split(" ");
        System.out.println(Arrays.toString(words));
        System.out.println("first word:" + words[0]);
        System.out.println("last word:" + words[words.length - 1]);
    }
}
