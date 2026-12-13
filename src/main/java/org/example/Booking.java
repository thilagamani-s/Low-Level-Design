package org.example;

public class Booking {
    private int bookingId;
    private int dropTime;
    private int amt;
    private Customer customer;

    Booking(int bookingId,int dropTime,int amt,Customer customer){
        this.bookingId=bookingId;
        this.dropTime=dropTime;
        this.amt=amt;
        this.customer=customer;
    }
    public int getBookingId(){
        return bookingId;
    }
    public  int getDropTime(){
        return  dropTime;
    }
    public int getAmt(){
        return amt;
    }
    public Customer getCustomer(){
        return customer;
    }

}
