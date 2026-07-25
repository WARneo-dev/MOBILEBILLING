package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;



@Entity
@Table(name = "bill_details")
@Data
public class BillDetailsResponse implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public BillDetailsResponse(){
		super();
	}
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;

	private String accountNumber;
	
	private double additionalEC;
    private double additionalSurcharge;
    private String address;
    
	private Double billAmount;
	private String billBasis;
    private String billedMonths;
	private Double billedUnitsKvah;
    
	private Double billedUnitsKwh;
    private String billNumber;
    
	private Double billUnits;
	private String blIssueDate;
    private String categoryCode;
	private Double capacitorCharge;
    private String city;
    private String categoryName;
    private Double compensation;
    private Double consumerCompensation;
    private String consumerName;
    private Double continuousSupplySurcharge;
    private Double contractedLoad;
    private Double currentDueAmount;
    private Double currentLPS;
    private Double currReadingKvah;
    private Double currReadingKwh;
    
    private Double departmentFixedChg;
  	private Double depSubsidyAmt;
  	private Double depSubsidyBillUnits;
    private String disconnectionDate;
    private String division;
    private String dueDate;
    private String ecSlabs;
    private Double edRate;
    private Double electricityDuty;
    private Double energyCharge;
    private Double excessDemand;
    private Double firstAmount;
    private String firstDate;
    private Double fixedCharge;
    private Double fuelCharge;
    private Double greenCess;
    private Double greenCessRate;
    private String groupNo;
    private Double lastPaidAmount;
    private String lastPaymentDate;
    private String loadUnit;
    private Double lpfSurcharge;
    private Double maxDemand;
    private Double mcgCharge;
    private Double mf;
    private String monthYear;
	private String meterNumber;
    private Double otherDues;
    private Double pf;
    private Double prevBillArrears;
    private String presentMeterStatus;
    private String prstRdgDate;
    private String previousMeterStatus;
    private String prevRdgDate;
    private Double prevReadingKvah;
    private Double prevReadingKwh;
    private Double provisionalAmount;
    private String  presentReadingDate;
	private String  previousReadingDate;
	private Double  previousReadingKvah;
	private Double  previousReadingKwh;
    private Double saubhagyaAmount;
    private String scno;
    private Double secondAmount;
    private String secondDate;
    private Double solarWaterRebate;
    private String status;
    private String statusmsg;
    private String statusMessage;
    private String subDivision;
    private String supplyType;
    private String tariffCategory;
    private Double thirdAmount;
    private String thirdDate;
    private Double totalCappingUnits;
    private Double remainingCappingUnits;
    private Double totalArrear;
    private Double totalPayableAmount;
    private Double voltageSupplyRebate;
    
    private Double latitude;
    private Double longitude;
    private Long userId;
    private LocalDateTime insertDate;
    private Integer rowStatus;
    private String imageName;
    
     
    public BillDetailsResponse(Long id,String consumerName, String accountNumber, String scno, String billNumber, 
    		Double billUnits,String blIssueDate, String categoryCode, Double billAmount,Double longitude, Double latitude, String billBasis, LocalDateTime insertDate ) 
    {
    	this.id = id;
    	this.consumerName = consumerName;
    	this.accountNumber = accountNumber;
    	this.scno = scno;
    	this.billNumber = billNumber;
    	this.billUnits = billUnits;
    	this.blIssueDate = blIssueDate;
    	this.categoryCode = categoryCode;
    	this.billAmount = billAmount;
    	this.longitude = longitude;
    	this.latitude = latitude;
    	this.billBasis = billBasis;
    	this.insertDate = insertDate;
    }
  
    
    public BillDetailsResponse(String accountNumber, String consumerName, String meterNumber,String	billNumber,	String billBasis, 
    		Double billUnits,Double billAmount,Double currReadingKwh, Double currReadingKvah, String imageName, String monthYear, 
    		Double longitude, Double latitude) 
       {
    	   this.accountNumber = accountNumber;
    	   this.consumerName = consumerName;
    	   this.meterNumber = meterNumber;
    	   this.billNumber = billNumber;
    	   this.billBasis = billBasis;
    	   try{
    		   this.billUnits =  billUnits;
    	   }
    	   catch(Exception e) {
    		   this.billUnits = 0.0;
    	   }
    	   
    	   try{
    		   this.billAmount = billAmount;
    	   }
    	   catch(Exception e) {
    		   this.billAmount = 0.0;
    	   }
    	   try{
    		   this.currReadingKwh =  currReadingKwh;
    	   }
    	   catch(Exception e) {
    		   this.currReadingKwh = 0.0;
    	   }
    	   try{
    		   this.currReadingKvah =  currReadingKvah;
    	   }
    	   catch(Exception e) {
    		   this.currReadingKvah = 0.0;
    	   } 
    	   
    	   this.imageName = accountNumber+"_"+monthYear.replace("/","")+".PNG";
    	   this.monthYear = monthYear;
    	   
    	   try{
    		   this.longitude = longitude;
    	   }
    	   catch(Exception e) {
    		   this.longitude = null;
    	   }
    	   
    	   try{
    		   this.latitude = latitude;
    	   }
    	   catch(Exception e) {
    		   this.latitude = null;
    	   }
    	   
    	   
        }
}
