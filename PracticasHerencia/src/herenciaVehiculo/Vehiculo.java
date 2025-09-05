package herenciaVehiculo;

public class Vehiculo {
	private String marca;
	private String modelo;
	private Integer age;
	private int kilometraje;
	//private boolean clasico;
	
	public Vehiculo(String marca, String modelo, Integer age,int kilometraje) {
		this.marca = marca;
		this.modelo = modelo;
		this.age = age;
		//this.clasico = clasico;

	}
	public String getMarca() {
		return marca;
	}
	public String getModelo() {
		return modelo;
	}
	public Integer age() {
		return age;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
		
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public void setAge(Integer age) {
		if( age > 0) {
			this.age = age;
			
		}else {
			System.out.println(" ingresa un año valido ");
		}
	}
	
	
	public void VerVehiculo(String marca, String modelo, Integer age, int kilometraje) {
		System.out.println(" el vehiculo es con marca" + marca + "el modelo es" + modelo + " y el año es de" + age + " con un kilometraje de " + kilometraje);
		
	}
	public void VerVehiculo() {
		VerVehiculo(this.marca, this.modelo, this.age, this.kilometraje);
	}
	
	public void EsViejo(String marca, String modelo, Integer age) {
		if ( age > 30) {
			System.out.println(" el carro es clasico porque tiene" + age +" años");
			
		}else {
			System.out.println(" el carro no es clasico porque tiene " + age +" y necesita por lo menos 30 años");
		}
			
	}
	
		
}