package in.sp.beans;

public class Address {
	 private String city;
	private int houseno;
	 private int pincode;

	
	
	 @Override
	public String toString() {
		return "Address [city=" + city + ", houseno=" + houseno + ", pincode=" + pincode + "]";
	}
	 public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getHouseno() {
		return houseno;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

}
