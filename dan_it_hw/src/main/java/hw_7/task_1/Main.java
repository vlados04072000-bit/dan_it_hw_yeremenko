package hw_7.task_1;

public class Main {
    public static void main(String[] args) {

        Warehouse<String> warehouse = new Warehouse<>();

        warehouse.addItem("Table");
        warehouse.addItem("Chair");
        warehouse.addItem("Lamp");

        System.out.println("Items in a warehouse: " + warehouse.viewItems());

        System.out.println("Count of items: "
                + warehouse.getItemCount());

        System.out.println("Warehouse is empty? "
                + warehouse.isEmpty());

        System.out.println("All items inside: "
                + warehouse.retrieveAll());

        System.out.println("Count now: "
                + warehouse.getItemCount());

        System.out.println("Warehouse is empty? "
                + warehouse.isEmpty());

        warehouse.addItem("Book");
        warehouse.addItem("Tank");

        System.out.println("New items: "
                + warehouse.viewItems());

        warehouse.clear();

        System.out.println("Count now: "
                + warehouse.viewItems());

        System.out.println("Warehouse is empty? "
                + warehouse.isEmpty());


    }
}
