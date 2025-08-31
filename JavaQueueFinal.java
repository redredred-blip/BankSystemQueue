import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Cust {
   String name;
    int num;

    Cust(String name, int num) {
        this.name = name;
       this.num = num;
    }

    public String toString() {
        return "[" + num + " - " + name + "]";
    }
}

public class BankQueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Cust> q = new LinkedList<>();
        int counter = 1;

            while (true) {
            System.out.println("\nBank Queue Menu");
            System.out.println("1. Add customer");
            System.out.println("2. Serve next");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            System.out.print("Enter: ");
            int ch = sc.nextInt();
            sc.nextLine(); 

                   switch (ch) {
                     case 1:
                    System.out.print("Enter name: ");
                    String cname = sc.nextLine();
                    Cust c = new Cust(cname, counter++);
                    q.add(c);
                    System.out.println("Added " + c);
                   break;
                case 2:
                 if (q.isEmpty()) {
                    System.out.println("No customer in queue.");
                   } else {
                   Cust serve = q.poll();
                  System.out.println("Serving " + serve);
                 }
                 break;
                case 3:
                   if (q.isEmpty()) {
                   System.out.println("Queue is empty.");
                  } else {
                  System.out.println("Queue: " + q);
                 }
                 break;
                case 4:
                 System.out.println("Exit...");
                 return;
                default:
                 System.out.println("Invalid choice");
        }
      }
   }
}