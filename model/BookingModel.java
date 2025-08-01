package model;

public class BookingModel {
    private int taxiid;
    private int customerid;
    private char from;
    private char to;
    private int pickuptime;
    private int droptime;
    private int fare;
    private int commission;
    public BookingModel(int taxiid,int customerid,char from, char to,int pickuptime,int droptime, int fare){
        this.taxiid=taxiid;
        this.customerid=customerid;
        this.from=from;
        this.to=to;
        this.fare=fare;
        this.commission=(fare/100)*30;
        this.pickuptime=pickuptime;
        this.droptime=droptime;

    }
    public void setTaxiId(int taxiid){
        this.taxiid=taxiid;
    }
    public void setCustomerId(int customerid){
        this.customerid=customerid;
    }
    public void setFrom(char from){
        this.from=from;
    }
    public void setTo(char to){
        this.to=to;
    }
    public void setPickupTime(int time){
        this.pickuptime=time;
    }
    public int getPickupTime(){
        return this.pickuptime;
    }
    public void setDropTime(int time){
        this.droptime=time;
    }
    public int getDropTime(){
        return this.droptime;
    }
    public void setFare(int fare){
        this.fare=fare;
    }
    public void setCommission(int commission){
        this.commission=commission;
    }
    public int getTaxiId(){
        return this.taxiid;
    }
    public int getCustomerId(){
        return this.customerid;
    }
    public char getFrom(){
        return this.from;
    }
    public char getTo(){
        return this.to;
    }
    public int getFare(){
        return this.fare;
    }
    public int getCommission(){
        return this.commission;
    }
}
