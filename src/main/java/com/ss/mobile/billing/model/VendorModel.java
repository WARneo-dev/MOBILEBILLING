package com.ss.mobile.billing.model;

import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

@Entity
@Table(name = "VENDOR_M")
@Where(clause = "RECORD_STATUS=1")
public class VendorModel extends ObjectModel {

	private static final long serialVersionUID = 1L;
	
	String vendorName;
	String email;
	String mobileNumber;
	String address1;
	String address2;
	String address3;
	String landmark;
	String city;
	String district;
	String state;

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress3() {
		return address3;
	}

	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		
		return "VendorModel [vendorName=" + vendorName + ", email=" + email + ", mobileNumber=" + mobileNumber
				+ ", address1=" + address1 + ", address2=" + address2 + ", address3=" + address3 + ", landmark="
				+ landmark + ", city=" + city + ", district=" + district + ", state=" + state + "]";
	}

}
