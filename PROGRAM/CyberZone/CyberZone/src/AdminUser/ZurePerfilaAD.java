package AdminUser;

import java.time.LocalDate;

public class ZurePerfilaAD {

	private int id_pertsona;
	private String rola;
	private LocalDate kontratazio_data;

	public ZurePerfilaAD(int id_pertsona, String rola, LocalDate kontratazio_data) {
		super();
		this.id_pertsona = id_pertsona;
		this.rola = rola;
		this.kontratazio_data = kontratazio_data;
	}

	public int getId_pertsona() {
		return id_pertsona;
	}

	public void setId_pertsona(int id_pertsona) {
		this.id_pertsona = id_pertsona;
	}

	public String getRola() {
		return rola;
	}

	public void setRola(String rola) {
		this.rola = rola;
	}

	public LocalDate getKontratazio_data() {
		return kontratazio_data;
	}

	public void setKontratazio_data(LocalDate kontratazio_data) {
		this.kontratazio_data = kontratazio_data;
	}

}