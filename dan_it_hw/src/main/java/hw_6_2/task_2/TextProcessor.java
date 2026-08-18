package hw_6_2.task_2;

import static java.awt.SystemColor.text;

public interface TextProcessor {
    String process(String text);

    default String removeDigits(String text) {
        return text.replace(".", "");
    }
}
