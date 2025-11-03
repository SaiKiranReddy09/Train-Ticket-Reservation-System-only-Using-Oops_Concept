package com.TrainTicket;

public class Booking {
	private static int bookingCounter=1;
	private final int bookingId;
	private final int userId;
	private final Train train;
	private String status;//"Confirmed" or "Cancelled"
	
	public Booking( int userId, Train train) {
		super();
		this.bookingId = bookingCounter++;
		this.userId = userId;
		this.train = train;
		this.status = "confirmed";
	}

	public String getStatus() {
		return status;
	}
	public int getBookingId() {
		return bookingId;
	}
	public int getUserId() {
		return userId;
	}
	public Train getTrain() {
		return train;
	}
	public void cancel() {
		this.status="cancelled";
	}
	  @Override
	    public String toString() {
	        return "Booking{" +
	                "bookingId=" + bookingId +
	                ", train=" + train.getName() +
	                ", route=" + train.getFrom() + "->" + train.getTo() +
	                ", status='" + status + '\'' +
	                '}';
	    }
	
	
	
	
	
	
	

}
