package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
 

import lombok.Data;

@Entity
@Table(name = "bill_details")
@Data
public class SolarBillDetailsResponse implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public SolarBillDetailsResponse(){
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
    private Double presReadingKvah;
    
    private Double prevReadingKwh;
    private Double presReadingKwh;
    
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
    /* Added New*/
    private Double solarEngChg;
    
    /* Solar Fields */
    private Double importPrevRdgKwh;
    private Double importPrstRdgKwh;
    private Double importPrevRdgKvah;
    private Double importPrstRdgKvah;
      
    private Double importRecordedKwh;
    private Double importRecordedKvah;
    
    private Double exportPrstRdgKvah;
    private Double exportPrevRdgKvah;
    private Double exportPrstRdgKwh;
    private Double exportPrevRdgKwh;
    
    private Double exportRecordedKvah;
    private Double exportRecordedKwh;
}
