package in.sp.beans;

public class Address {
	 private String city;
	private int houseno;
	 private int pincode;

	
	
	 @Override
	public String toString() {
		return "Address [city=" + city + ", houseno=" + houseno + ", pincode=" + pincode + "]";
	}



	 public Address(String city, int houseno, int pincode) {
		super();
		this.city = city;
		this.houseno = houseno;
		this.pincode = pincode;
	 }
	
}
