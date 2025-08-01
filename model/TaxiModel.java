package model;

import java.util.ArrayList;

public class TaxiModel {
    int taxiid;
    String name;
    String password;
    char currentlocation;
    int totalearnings;
    int zulacommission;
    boolean isLogin;
    ArrayList<BookingModel> summary;

    public TaxiModel(int id,String name,String password, char currlocation){
        this.taxiid=id;
        this.name=name;
        this.password=password;
        this.currentlocation=currlocation;
        this.totalearnings=0;
        this.zulacommission=0;
        this.isLogin=false;
        this.summary=new ArrayList<>();
    }
    public int getId(){
        return this.taxiid;
    }
    public String getName(){
        return this.name;
    }
    public String getpassword(){
        return this.password;
    }
    public char getCurrentLocation(){
        return this.currentlocation;
    }
    public int getTotalEarnings(){
        return this.totalearnings;
    }
    public int getZulaCommission(){
        return this.zulacommission;
    }
    public boolean getIsLogin(){
        return this.isLogin;
    }
    public ArrayList<BookingModel> getSummary(){
        return this.summary;
    }
    public void setTaxiId(int TaxiId){
        this.taxiid=TaxiId;
    }
    public void setName(String Name){
        this.name=Name;
    }
    public void setPassword(String Password){
        this.password=Password;
    }
    public void setCurrentLocation(char location){
        this.currentlocation=location;
    }
    public void setTotalEarnings(int totalearnings){
        this.totalearnings=totalearnings;
    }
    public void setLogin(boolean isLogin){
        this.isLogin=isLogin;
    }
    public void setZulaCommission(int commission){
        this.zulacommission=commission;
    }
    public void setSummary(ArrayList<BookingModel> summary){
        this.summary=summary;
    }
}
