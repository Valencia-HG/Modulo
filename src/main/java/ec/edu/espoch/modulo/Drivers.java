
package ec.edu.espoch.modulo;

public class Drivers {
    public String name;
    public String lastName;
    public int id;
    public int idDrivers;
    public String esperience;

    public Drivers() {
    }

    public Drivers(String name, String lastName, int id, int idDrivers, String esperience) {
        this.name = name;
        this.lastName = lastName;
        this.id = id;
        this.idDrivers = idDrivers;
        this.esperience = esperience;
    }
    
 public void exceedExperience ( ){
     System.out.println("Ingrese sus Nombres"+ this.name);
     System.out.println("ingrese sus Apellidos"+ this.lastName);
     System.out.println("ingrese su cedula de identidad"+ this.id);
     System.out.println("ingrese su identificador de conductor"+ this.idDrivers);
     System.out.println("Ingrese su experiencia" + this.esperience);
 }
}
