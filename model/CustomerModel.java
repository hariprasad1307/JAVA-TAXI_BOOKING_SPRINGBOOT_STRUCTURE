package model;
import java.util.*;

public class CustomerModel {
    private int custid;
    private String name;
    private String password;
    private ArrayList<BookingModel> summary;
    private boolean isLogin;
    public CustomerModel(int custid,String name,String password){
        this.custid=custid;
        this.name=name;
        this.password=password;
        this.summary=new ArrayList<>();
        this.isLogin=false;

    }
    public int getCustomerId() {
        return custid;
    }
    public String getName() {
        return name;
    }
    public String getPassword() {
        return password;
    }
    public ArrayList<BookingModel> getSummary() {
        return summary;
    }
    
    public boolean getLogin(){
        return isLogin;
    }
    public void setCustomerid(int custid) {
        this.custid = custid;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setSummary(ArrayList<BookingModel> summary) {
        this.summary=summary;
        
    }
    public void setLogin(boolean isLogin) {
        this.isLogin = isLogin;
    }

}
