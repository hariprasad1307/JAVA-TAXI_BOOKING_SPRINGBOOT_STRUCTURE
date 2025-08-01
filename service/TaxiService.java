package service;
import java.util.*;

import model.BookingModel;
import model.TaxiModel;


public class TaxiService {
     TaxiModel taximodel;
    private final ArrayList<TaxiModel> taxis=new ArrayList<>();
     TaxiModel currentTaxi;
    Scanner inp=new Scanner(System.in);

    public TaxiService(){
        
        taxis.add(new TaxiModel(1,"zula1","zula123",'A'));
        taxis.add(new TaxiModel(2,"zula2","zula123",'E'));
        taxis.add(new TaxiModel(3,"zula3","zula123",'C'));
        currentTaxi=null;
    }

    public ArrayList<TaxiModel> getTaxis(){
        return taxis;
    }
   
    public void TaxiLogin(){
        System.out.println("zula welcomes you, Enter your name: ");
        
        String name=inp.nextLine();
        
        System.out.print("Enter your password: ");
        String password=inp.nextLine();
        
        for(TaxiModel taxi:taxis){
            if(taxi.getName().equals(name)&&taxi.getpassword().equals(password)){
                taxi.setLogin(true);
                currentTaxi=taxi;
                break;
            }
        
        }
        if(currentTaxi!=null){
            System.out.println("Taxi driver logined successfully");
            while(true){
                System.out.println("1. Summary details.");
                System.out.println("2. Logout");
                int choice=inp.nextInt();
                switch(choice){
                    case 1:
                        SummaryDetails();
                        break;
                    case 2:
                        Logout();
                        return ;
                    default:
                        System.out.println("comes out..");
                        inp.nextLine();
                        return;
                }
            }

        }
        else{
            System.out.println("taxi driver not found..");
        }
        
    }
    public void SummaryDetails(){
        System.out.printf("Taxi-%d details:\n",currentTaxi.getId());
        System.out.printf("%-10s %-15s %-5s %-5s %-5s %-15s\n","Taxi-Id","Customer-Id","From","To","Fare","Commission");
            
        for(BookingModel bookings:currentTaxi.getSummary()){
            System.out.printf("%-10s %-15s %-5s %-5s %-5s %-15s\n",bookings.getTaxiId(),bookings.getCustomerId(),bookings.getFrom(),bookings.getTo(),bookings.getFare(),bookings.getCommission());
 


        }
        
    }
    public void Logout(){
        currentTaxi.setLogin(false);
    }
    public boolean isAvailable(TaxiModel taxi,int pickup){
        if(taxi.getIsLogin()){
            if(taxi.getSummary().size()==0){
                return true;
            }
            BookingModel lastsummary=taxi.getSummary().get(taxi.getSummary().size()-1);
            if(lastsummary!=null){
                int droptime=lastsummary.getDropTime();
                if(droptime<=pickup){
                    return true;
                }
            }
        

        }
        return false;
        
    }
    
}
