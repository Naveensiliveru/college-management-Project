package com.naveenit.entity;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity

@Table (name ="account_table")
public class Account {
	
	     @Override
	public String toString() {
		return "Account [holderName=" + holderName + ", branch=" + branch + ", accountPk=" + accountPk + "]";
	}
		private String holderName;
	      private String branch;
	       @EmbeddedId
	      private AccountPk accountPk;
	       
		public String getHolderName() {
			return holderName;
		}
		public void setHolderName(String holderName) {
			this.holderName = holderName;
		}
		public String getBranch() {
			return branch;
		}
		public void setBranch(String branch) {
			this.branch = branch;
		}
		public AccountPk getAccountPk() {
			return accountPk;
		}
		public void setAccountPk(AccountPk accountPk) {
			this.accountPk = accountPk;
		}
	       

}
