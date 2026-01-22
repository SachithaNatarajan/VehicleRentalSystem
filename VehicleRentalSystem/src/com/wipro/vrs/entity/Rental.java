package com.wipro.vrs.entity;

import java.time.LocalDate;
public class Rental {
     private String rentalId;
     private String customerId;
     private String vehicleId;
     private double totalCharge;
     private boolean closed;
     private LocalDate startDate;
     private LocalDate expectedEndDate;
     private LocalDate actualEndDate;
      
	public Rental(String rentalId, String customerId, String vehicleId, LocalDate startDate, LocalDate actualEndDate,LocalDate expectedEndDate) {
		this.rentalId = rentalId;
		this.customerId = customerId;
		this.vehicleId = vehicleId;
		this.startDate = startDate;
		this.actualEndDate = actualEndDate;
		this.expectedEndDate = expectedEndDate;
		
	}
	public String getRentalId() {
		return rentalId;
	}
	public void setRentalId(String rentalId) {
		this.rentalId = rentalId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public double getTotalCharge() {
		return totalCharge;
	}
	public void setTotalCharge(double totalCharge) {
		this.totalCharge = totalCharge;
	}
	public boolean isClosed() {
		return closed;
	}
	public void setClosed(boolean closed) {
		this.closed = closed;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getExpectedEndDate() {
		return expectedEndDate;
	}
	public void setExpectedEndDate(LocalDate expectedEndDate) {
		this.expectedEndDate = expectedEndDate;
	}
	public LocalDate getActualEndDate() {
		return actualEndDate;
	}
	public void setActualEndDate(LocalDate actualEndDate) {
		this.actualEndDate = actualEndDate;
	}
	@Override
	public String toString() {
		return "Rental [rentalId=" + rentalId + ", customerId=" + customerId + ", vehicleId=" + vehicleId
				+ ", totalCharge=" + totalCharge + ", closed=" + closed + ", startDate=" + startDate
				+ ", expectedEndDate=" + expectedEndDate + ", actualEndDate=" + actualEndDate + "]";
	}
    
}
