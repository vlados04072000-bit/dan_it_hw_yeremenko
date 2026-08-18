package hw_6_2.task_2;

public class Main {
    public static void main(String[] args) {

        UpperCaseProcessor upperCaseProcessor = new UpperCaseProcessor();
        ReverseProcessor reverseProcessor = new ReverseProcessor();
        TrimProcessor trimProcessor = new TrimProcessor();

        String text = "     String. .for. .changing. .and. .testing.      ";

        System.out.println("UpperCase:");
        System.out.println(upperCaseProcessor.removeDigits(text));
        System.out.println(upperCaseProcessor.process(text));


        System.out.println();

        System.out.println("Reverse:");
        System.out.println(reverseProcessor.removeDigits(text));
        System.out.println(reverseProcessor.process(text));


        System.out.println();

        System.out.println("Trim:");
        System.out.println(trimProcessor.removeDigits(text));
        System.out.println(trimProcessor.process(text));


    }
}
