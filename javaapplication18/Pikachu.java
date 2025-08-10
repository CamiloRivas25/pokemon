
package javaapplication18;


public class Pikachu extends Pokemon implements IElectrico{

    public Pikachu() {
    }

    
    
    @Override
    protected void atacarPlacaja() {
        System.out.println("Hola soy Pikachu y este es mi ataque Placaje");
        }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Pikachu y este es mi ataque Arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Pikachu y este es mi ataque Mordisco");
    }

    @Override
    public void atacarImpactrueno() {
        System.out.println("Hola soy pikachu y este es mi ataque Impactrueno");
    }

    @Override
    public void atacarPunioTrueno() {
        System.out.println("Hola soy pikachu y este es mi ataque Puño Trueno");
    }
    
}
