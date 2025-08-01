
import service.*;
import java.util.*;

class Main{
    static Scanner inp=new Scanner(System.in);

    public static void main(String [] args){
        CustomerService customerService = new CustomerService();
        TaxiService taxiService=new TaxiService();

        while(true){
            System.out.println("1. Customer Login");
            System.out.println("2. Taxi Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice=inp.nextInt();
            switch (choice) {
                case 1:
                    customerService.CustomerLogin(taxiService);
                    break;
                case 2:
                    taxiService.TaxiLogin();
                    break;
                case 3:
                    System.out.println("Exiting the application...");
                    inp.close();
                    return;
                default:
                    System.out.println("Enter a valid choice.");
                    break;
            }
        }
        

    }

}