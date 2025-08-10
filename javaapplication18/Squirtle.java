
package javaapplication18;


public class Squirtle extends Pokemon implements IAgua{

    public Squirtle() {
    }
    
    

    @Override
    protected void atacarPlacaja() {
        System.out.println("Hola soy Squirtle y este es mi ataque placaje");    
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Squirtle y este es mi ataque Arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Squirtle y este es mi ataque Mordisco");
        }

    @Override
    public void atacarHidrobomba() {
        System.out.println("Hola soy Squirtle y este es mi ataque Hidrobomba");
    }

    @Override
    public void atacarBurbuja() {
        System.out.println("Hola soy Squirtle y este es mi ataque Burbuja");
    }

    @Override
    public void atacarPistoladeAgua() {
        System.out.println("Hola soy Squirtle y este es mi ataque Pistola de Agua");
    }
    
}
