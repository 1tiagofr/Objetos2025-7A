package module_1;

public class Component {
	private String name;
	private String symbol;
	private double value;
	private String unity;
	
	public Component() {
	}
	public Component(String pName, String pSym, double pValue, String pUni) {
		name = pName;
		symbol = pSym;
		value = pValue;
		unity = pUni;
		
	}
	public void setName(String pName) {
		name = pName;
	}
	public String getName() {
		return name;
	}
	public void setSymbol(String pSym) {
			symbol = pSym;
	}
	public String getSymbol() {
		return symbol;
	}
	public void setValue(double pValue) {
		value = pValue;
	}
	public double getValue() {
		return value;
	}
	public void setUnity(String pUni) {
			unity = pUni;
	}
	public String getUnity() {
			return unity;
	}
	
	
}
