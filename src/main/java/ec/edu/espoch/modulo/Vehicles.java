package ec.edu.espoch.modulo;
public class Vehicles {
    
         public int code;
         public String licensePlate;
         public String brand;
         public int capacidadMax;
         public float batteryLevel;
         public boolean operatingCondition;

    public Vehicles() {
    }

    public Vehicles(int code, String licensePlate, String brand, int capacidadMax, float batteryLevel, boolean operatingCondition) {
        this.code = code;
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.capacidadMax = capacidadMax;
        this.batteryLevel = batteryLevel;
        this.operatingCondition = operatingCondition;
    }
        public void resgistered (){
            System.out.println("Ingrese el codigo del vehiculo"+this.code);
            System.out.println("Ingrese el Nivel de Bateria"+this.batteryLevel);
            System.out.println("Ingrese la marca de su vehiculo"+this.brand);
            System.out.println("Ingrese la Placa de su vehiculo"+this.licensePlate);
            System.out.println("Ingrese la Capacidad maxima de carga de su vehiculo"+this.capacidadMax);
            
        }
}
