package org.example;

import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Taxi> taxis;
    int bookingId = 1;

    BookingSystem(int taxicnt) {
        taxis = new ArrayList<>();
        for (int i = 1; i <= taxicnt; i++) {
            taxis.add(new Taxi(i));
        }
    }
        private int calculateCharges(char pickup,char drop){
                int charges = 100;
                 int distance = Math.abs(pickup - drop) * 15;
                 distance -= 5;
                 charges += distance*10;
                 return charges;
        }
        Taxi findTaxi(char pickup,int pickupTime) {
            List<Taxi> freeTaxis = new ArrayList<>();
            for (Taxi t : taxis) {
                if (t.getFreeTime() <= pickupTime) {
                    freeTaxis.add(t);
                }
            }
            if (freeTaxis.isEmpty()) {
                return null;
            }

            int minDistance = Integer.MAX_VALUE;
            for (Taxi t : freeTaxis) {
                int distance = Math.abs(pickup - t.getCurrentSpot());
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
            List<Taxi> closest = new ArrayList<>();
            for (Taxi t : freeTaxis) {
                int distance = Math.abs(pickup - t.getCurrentSpot());
                if (distance == minDistance) {
                    closest.add(t);
                }
            }
            Taxi selected = closest.get(0);
            for (Taxi t : closest) {
                if (t.getEarnings() < selected.getEarnings()) {
                    selected = t;
                }
            }
            return selected;
        }

            void bookTaxi(Customer c) {
                Taxi selected = findTaxi(c.getPickup(), c.getPickuptime());

                if (selected == null) {
                    System.out.println("No Taxi is Available");
                    return;
                }
                int travelTime = Math.abs(c.getPickup() - c.getDrop());
                int dropTime = c.getPickuptime() + travelTime;
                int charges = calculateCharges(c.getPickup(), c.getDrop());
                Booking booking = new Booking(bookingId, dropTime, charges, c);
                bookingId++;
                selected.assignBookings(booking);
                selected.setFreeTime(dropTime);
                selected.setEarnings(selected.getEarnings() + charges);
                selected.setCurrentSpot(c.getDrop());
                System.out.println("Taxi :" + selected.getTaxiId() + " is allocated");
            }
            void displayTaxi(){
                for(Taxi t:taxis){
                    System.out.println("Taxi-"+t.getTaxiId()+","+ "Earnings:"+t.getEarnings());
                }
                }
        }

