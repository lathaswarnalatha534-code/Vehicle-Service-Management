package com.example.model;
import java.time.LocalDate;
public class ServiceRecord {
 private final int id; private final String customerName,phone,vehicleNumber,vehicleModel,serviceType; private final LocalDate bookingDate; private String status="Pending";
 public ServiceRecord(int id,String name,String phone,String number,String model,String type,LocalDate date){this.id=id;this.customerName=name;this.phone=phone;this.vehicleNumber=number;this.vehicleModel=model;this.serviceType=type;this.bookingDate=date;}
 public int getId(){return id;} public String getCustomerName(){return customerName;} public String getPhone(){return phone;} public String getVehicleNumber(){return vehicleNumber;} public String getVehicleModel(){return vehicleModel;} public String getServiceType(){return serviceType;} public LocalDate getBookingDate(){return bookingDate;} public String getStatus(){return status;} public void setStatus(String s){status=s;}
 public int getEstimatedCost(){return switch(serviceType){case "Full Service"->2500;case "Oil Change"->900;case "General Repair"->1500;case "Brake Service"->1800;default->700;};}
}