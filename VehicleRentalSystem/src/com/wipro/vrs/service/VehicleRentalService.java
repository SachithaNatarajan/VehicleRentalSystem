package com.wipro.vrs.service;

import java.time.LocalDate;
import java.util.ArrayList;
import com.wipro.vrs.entity.Customer;
import com.wipro.vrs.entity.Vehicle;
import com.wipro.vrs.util.InvalidCustomerException;
import com.wipro.vrs.util.RentalOperationException;
import com.wipro.vrs.util.VehicleNotAvailableException;
import com.wipro.vrs.entity.Rental;
import java.time.temporal.ChronoUnit;


public class VehicleRentalService {
	
	private ArrayList<Vehicle> vehicles;
	private ArrayList<Customer> customers;
	private ArrayList<Rental> rentals;
	
    public VehicleRentalService(ArrayList<Vehicle> vehicles,ArrayList<Customer> customers,ArrayList<Rental> rentals) {
    	this.customers=customers;
    	this.rentals=rentals;
    	this.vehicles=vehicles;
    }
    
    public boolean validateCustomer(String customerId) throws InvalidCustomerException{
    		if(customerId==null || customerId.isEmpty()) {
    			throw new InvalidCustomerException();
    		}
    		for(Customer cust:customers)
        	{
        		if(cust.getCustomerId().equals(customerId))
        			return true;
        	}
    		throw new InvalidCustomerException();
    }
     public boolean checkVehicleAvailability(String vehicleId) throws VehicleNotAvailableException {
    	for(Vehicle vehicle:vehicles)
    	{
    		if(vehicle.getVehicleId().equals(vehicleId))
    		{
    			if(vehicle.isAvailable())
    			return true;
    			else
    			throw new VehicleNotAvailableException();
    		}
    	}
    	throw new VehicleNotAvailableException();
    }

	public Rental startRental(String customerId, String vehicleId, int days) throws InvalidCustomerException, VehicleNotAvailableException,RentalOperationException {
    	validateCustomer(customerId);
    	checkVehicleAvailability(vehicleId);
    	if(days<=0)
    	{
    		throw new RentalOperationException();
    	}
    	Vehicle vehicle=null;
    	for(Vehicle v:vehicles)
    	{
    		if(v.getVehicleId().equals(vehicleId)) {
    			vehicle=v;
    		    break;
    		}	
    	}
    	Customer customer=null;
    	for(Customer c:customers)
    	{
    		if(c.getCustomerId().equals(customerId)) {
    			customer=c;
    			break;
    		}
    	}
    	if(customer==null||vehicle==null)
    		throw new RentalOperationException();
    	LocalDate startDate=LocalDate.now();
    	LocalDate expectedEndDate=startDate.plusDays(days);
    	
    	String rentalId="R"+(rentals.size()+1);
    	Rental rent=new Rental(rentalId,customerId,vehicleId,startDate,null,expectedEndDate);

    	rent.setClosed(false);
    	rentals.add(rent);
    	vehicle.setAvailable(false);
    	customer.setActiveRentals(customer.getActiveRentals()+1);
    	return rent;
    }
    
    public double endRental(String rentalId,LocalDate actualEndDate) throws RentalOperationException{
    	Rental rental = null; 
    	for (Rental r : rentals) { 
    		   if (r.getRentalId().equals(rentalId)) { 
    		    rental = r; 
    		    break; 
    		   } 
    	} 
    	if(rental==null||rental.isClosed())
    		throw new RentalOperationException();
    	
    	rental.setActualEndDate(actualEndDate);
    	rental.setClosed(true);
    	
    	Vehicle vehicle=null;
    	for(Vehicle v:vehicles)
    	{
    		if(v.getVehicleId().equals(rental.getVehicleId())) {
    			vehicle=v;
    		    break;
    		}	
    	}
    	Customer customer=null;
    	for(Customer c:customers)
    	{
    		if(c.getCustomerId().equals(rental.getCustomerId())) {
    			customer=c;
    			break;
    		}
    	}
    	if(customer==null||vehicle==null)
    		throw new RentalOperationException();
    	
    	vehicle.setAvailable(true);
    	customer.setActiveRentals(customer.getActiveRentals()-1);
		double charge=calculateCharge(rental,customer.getCustomerType(),vehicle.getBaseDailyRate());
		rental.setTotalCharge(charge);
		return charge;
    	
    }
    
    private double calculateCharge(Rental rental,String customerType,double baseDailyRate) {
    	long usedDays=ChronoUnit.DAYS.between(rental.getStartDate(), rental.getActualEndDate());
    	if(usedDays<=0) {
    		usedDays=1;
    	}
		double amount=usedDays * baseDailyRate;
		if (rental.getActualEndDate().isAfter(rental.getExpectedEndDate())) {
			long lateDays=ChronoUnit.DAYS.between(rental.getExpectedEndDate(),rental.getActualEndDate());
			amount+=lateDays*200;
		}
	    if ("CORPORATE".equalsIgnoreCase(customerType)) {
	        amount = amount * 0.9;
	    }
     return amount;
    }
}
