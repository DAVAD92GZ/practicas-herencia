package herenciaVehiculo;

public class Elicotero extends Vehiculo{
	int fly;
	
	public Elicotero(String marca, String modelo, Integer age, int kilometraje, int fly) {
		super(marca,modelo, age, kilometraje);
		this.fly = fly;
	}
	
	public void VerElicotero(String marca, String modelo, Integer age) {
		super.VerVehiculo(marca, modelo,age);
		
	}
	public void EsViejo(String marca, String modelo, Integer age) {
		super.EsViejo(marca, modelo, age);
	}
	
	public int MetersFly(int fly, int kilometraje) {
		if (fly > 30) {
			int distancia = (fly * kilometraje); 
			return distancia;
		}else {
			return 30;
		}
		
	}
	

}
