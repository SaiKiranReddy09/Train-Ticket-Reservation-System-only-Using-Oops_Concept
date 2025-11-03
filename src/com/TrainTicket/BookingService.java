package com.TrainTicket;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookingService {
	private  final List<Booking> bookings=new ArrayList<>();
    private final List<Train> trains=new ArrayList<>();
    
    
    
    public BookingService() {
    	trains.add(new Train(1,"Express A","CityX","CityY",100));
    	trains.add(new Train(2,"Superfast B","CityY","CityZ",50));
    	trains.add(new Train(3,"Local C","CityX","CityZ",200));
    }
    
    public List<Train> listtrains(){
    	return new ArrayList<>(trains);
    }
    
    public Booking createbooking(int id,int trainId) {
    	Train train=trains.stream().filter(t->t.getId()==trainId).findFirst().orElse(null);
    	if(train==null)
    		return null;
    	Booking b=new Booking(id,train);
    	bookings.add(b);
    	return b;
    	
    }
    public List<Booking> getbookingsForuser(int userId) {
        return bookings.stream().filter(b -> b.getUserId() == userId).collect(Collectors.toList());
    }
    public boolean cancelBooking(int userId, int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId && b.getUserId() == userId) {
                if (!b.getStatus().equals("CANCELLED")) {
                    b.cancel();
                    return true;
                }
            }
        }
        return false;
    }
}
