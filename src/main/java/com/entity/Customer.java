package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
	@Table(name="customer")
	public class Customer {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		@Column(name="customer_id")
		private Integer customerId;
		
		@Column(name="customer_name")
		private String customerName;
		@Column(name="phone")
		private Integer phone;
		public void setPhone(Integer phone) {
			this.phone = phone;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		@Column(name="address")
		private String address;

		
		
		public Integer getCustomerId() {
			return customerId;
		}
		public void setCustomerId(Integer customerId) {
			this.customerId=customerId;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName=customerName;
			}
		public String getAddress() {
			return address;
		}
		public void setAdress(String adress) {
			this.address=adress;
			}
		public Integer getPhone() {
			return phone;
		}
		public void setphone(Integer phone) {
			this.phone=phone;
		}
	
}
