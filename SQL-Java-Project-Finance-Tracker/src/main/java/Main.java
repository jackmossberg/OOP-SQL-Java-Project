import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TransactionDAO dao = new TransactionDAO();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n---finance manager---");
            System.out.println(
                    """
                            1. [view] transactions
                            2. [add] income/expense
                            3. [delete] Entry
                            4. [upd]ate transaction
                            5. [exit]
                            """
            );
            System.out.print("input: ");
            String in = input.nextLine();

            if (Objects.equals(in, "view")) {
                System.out.println("id----|-mode-----|-catagory---------|-amount----|-description");
                dao.readAll().forEach(System.out::println);

            } else if (Objects.equals(in, "add")) {
                System.out.print("description: ");
                String d = input.nextLine();
                System.out.print("amount: ");
                double a = Double.parseDouble(input.nextLine());
                System.out.print("category: ");
                String c = input.nextLine();
                System.out.print("is income? y/n: ");
                boolean inc = input.nextLine().equalsIgnoreCase("y");

                dao.create(new Transaction(d, a, c, inc));
                System.out.println("transaction saved to db");

            } else if (Objects.equals(in, "delete")) {
                System.out.print("enter id to delete: ");
                int id = Integer.parseInt(input.nextLine());
                dao.delete(id);
                System.out.println("deleted: " + id);

            } else if (Objects.equals(in, "exit")) {
                break;

            } else if (Objects.equals(in, "upd")) {
                System.out.print("ID of the transaction to update: ");
                int id = Integer.parseInt(input.nextLine());

                System.out.print("enter new description: ");
                String description = input.nextLine();

                System.out.print("enter new amount: ");
                double amount = Double.parseDouble(input.nextLine());

                dao.update(id, description, amount);
            }
        }
    }
}