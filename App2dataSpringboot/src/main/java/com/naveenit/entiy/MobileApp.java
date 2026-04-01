package com.naveenit.entiy;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
@Data
@Entity

@Table(name="mobileApp")
public class MobileApp {
	
	
	@Id
	 private  Integer  mobileId;
	  private String mobilename;
	   private   double mobileRam;
	    private double  mobilePrice;
	     @Override
		public String toString() {
			return "MobileApp [mobileId=" + mobileId + ", mobilename=" + mobilename + ", mobileRam=" + mobileRam
					+ ", mobilePrice=" + mobilePrice + ", mobileRelease=" + mobileRelease + "]";
		}
		private String   mobileRelease;
		public Integer getMobileId() {
			return mobileId;
		}
		public void setMobileId(Integer mobileId) {
			this.mobileId = mobileId;
		}
		public String getMobilename() {
			return mobilename;
		}
		public void setMobilename(String mobilename) {
			this.mobilename = mobilename;
		}
		public double getMobileRam() {
			return mobileRam;
		}
		public void setMobileRam(double mobileRam) {
			this.mobileRam = mobileRam;
		}
		public double getMobilePrice() {
			return mobilePrice;
		}
		public void setMobilePrice(double mobilePrice) {
			this.mobilePrice = mobilePrice;
		}
		public String getMobileRelease() {
			return mobileRelease;
		}
		public void setMobileRelease(String releaseDate) {
			this.mobileRelease = releaseDate;
		}

	     
	     
}
