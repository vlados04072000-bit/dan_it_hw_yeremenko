package hw_11.task_1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        MyBrowser myBrowser = new MyBrowser();
        MyFile myFile = new MyFile();

        List<CanBeClosed> entities = new ArrayList<>();

        entities.add(myBrowser);
        entities.add(myFile);

        SessionCloser sessionCloser = (List) -> {
            for (CanBeClosed entity : List) {
                entity.close();
            }

        };
        sessionCloser.closeSession(entities);




    }
}
