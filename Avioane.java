package ro.emanuel.pojo;

public class Avioane {
	
	private int id;
	private String nume;
	private String tip;
	
	
	
	public Avioane() {
		super();
	}
	public Avioane(int id, String nume, String tip) {
		super();
		this.id = id;
		this.nume = nume;
		this.tip = tip;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNume() {
		return nume;
	}
	public void setNume(String nume) {
		this.nume = nume;
	}
	public String getTip() {
		return tip;
	}
	public void setTip(String tip) {
		this.tip = tip;
	}
	

}