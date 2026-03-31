package in.sp.bean;

public class Address {
	private int houseno;
	private String city;
	private int pincode;
	public void setHouseno(int houseno) {
		System.out.println("sttter method hose no");
		this.houseno = houseno;
	}
	public void setCity(String city) {
		System.out.println("sttter   method of city");
		this.city = city;
	}
	public void setPincode(int pincode) {
		System.out.println("sttter method pincode ");
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		return "Address [houseno=" + houseno + ", city=" + city + ", pincode=" + pincode + "]";
	}
	

}
