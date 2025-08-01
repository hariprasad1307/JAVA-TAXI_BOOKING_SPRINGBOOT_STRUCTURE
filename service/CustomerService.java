package service;

import model.BookingModel;
import model.CustomerModel;
import model.TaxiModel;

import java.util.*;

public class CustomerService {
    private ArrayList<CustomerModel> customers;
    private TaxiService ts;
    private CustomerModel customermodel;
    private CustomerModel currentcustomer;
    Scanner inp=new Scanner(System.in);
     
    public CustomerService(){
        customers=new ArrayList<>();
        customermodel=new CustomerModel(1,"hari","hari123"); 
        customers.add(customermodel);
        
        
        currentcustomer=null;
    }
    
    public void CustomerLogin(TaxiService taxiService){
        this.ts=taxiService;
        
        System.out.println("zula welcomes you, Enter your name: ");
        String name=inp.nextLine();
        System.out.print("Enter your password: ");
        String password=inp.nextLine();
        for(CustomerModel customer: customers){
            if(customer.getName().equals(name)&&customer.getPassword().equals(password)){
                currentcustomer=customer;
                break;
            }
        }
        if(currentcustomer!=null){
            currentcustomer.setLogin(true);
            System.out.println("Customer Login Sucessfully..");
            while(true){
                System.out.println("1. Book a cab");
                System.out.println("2. Summary details");
                System.out.println("3. Logout");
                System.out.println("Enter your choice: ");
                int choice=inp.nextInt();
                switch(choice){
                    case 1:
                        BookCab();
                        break;
                    case 2:
                        SummaryDetails();
                        break;
                    case 3:
                        Logout();
                        return ;
                        
                    default:
                     System.out.println("Invalid choice.. please try again.");
                     break;
                }

            }
             
        }
        else{
            System.out.print("Enter correct details");
        }
    }
    public void BookCab(){
        System.out.println("Enter your Pickup Location: ");
        char pickup=inp.next().toUpperCase().charAt(0);
        System.out.print("Enter your Drop Location: ");
        char drop=inp.next().toUpperCase().charAt(0);
        System.out.print("Enter your pickup time: ");
        int time=inp.nextInt();
        TaxiModel selectedtaxi=null;
        int minDistance=Integer.MAX_VALUE;
        for(TaxiModel taxi:ts.getTaxis()){
            if(ts.isAvailable(taxi,time)){
                System.out.printf("Taxi-%d is available at %d time\n",taxi.getId(),time);
                int distance=CalculateDistance(taxi.getCurrentLocation(),pickup);
                if(distance<minDistance){
                    minDistance=distance;
                    selectedtaxi=taxi;
                }
                else if(distance==minDistance&&taxi.getTotalEarnings()<selectedtaxi.getTotalEarnings()){
                    minDistance=distance;
                    selectedtaxi=taxi;
                }
            }
        }
        if(selectedtaxi!=null){
            
            int currentfare=CalculateDistance(pickup, drop)*10;
            int currentcommission=(currentfare/100)*30;
            System.out.print(currentcommission+""+currentfare);
            System.out.println("Taxi-"+selectedtaxi.getId()+" is allocated...");
            selectedtaxi.setCurrentLocation(drop);
            selectedtaxi.setTotalEarnings(currentfare+selectedtaxi.getTotalEarnings());
            selectedtaxi.setZulaCommission(selectedtaxi.getZulaCommission()+currentcommission);
            int droptime=time*minDistance;
            BookingModel newcustomerSummary=new BookingModel(selectedtaxi.getId(),currentcustomer.getCustomerId(),pickup,drop,time,droptime,currentfare);
            ArrayList<BookingModel> existingcustomersummary=currentcustomer.getSummary();
            existingcustomersummary.add(newcustomerSummary);
            currentcustomer.setSummary(existingcustomersummary);
            ArrayList<BookingModel> existingtaxisummary=currentcustomer.getSummary();
            BookingModel newtaxiSummary=new BookingModel(selectedtaxi.getId(),currentcustomer.getCustomerId(),pickup,drop,time,droptime,currentfare);

            existingtaxisummary.add(newtaxiSummary);
            selectedtaxi.setSummary(existingtaxisummary);
        }

    }
    public int returnPosition(char a){
        char[] locations={'A','B','C','D','E'};
        for(int i=0;i<locations.length;i++){
            System.out.print("he");
            if(locations[i]==a){
                return i;
            
            }
        }
        return -1;
    }
    public int CalculateDistance(char source,char destination){
        
        char[] distanceorigin={0,4,9,15,19};
        
        int customerposition=distanceorigin[returnPosition(source)];
        int driverposition=distanceorigin[returnPosition(destination)];
        int distance=driverposition-customerposition;
        if(distance<0){
            distance=distance*-1;
        }
        System.out.println("distance:"+distance);
        return distance;
        
    }
    public void SummaryDetails(){
        System.out.printf("Taxi-%d details:\n",currentcustomer.getCustomerId());
        System.out.printf("%-10s %-15s %-5s %-5s %-5s\n","Taxi-Id","Customer-Id","From","To","Fare");
            
        for(BookingModel bookings:currentcustomer.getSummary()){
            System.out.printf("%-10s %-15s %-5s %-5s %-5s %-15s\n",bookings.getTaxiId(),bookings.getCustomerId(),bookings.getFrom(),bookings.getTo(),bookings.getFare(),bookings.getCommission());
 


        }
        
    }
    public void Logout(){
        currentcustomer.setLogin(false);
        currentcustomer=null;
    }
            
}
