/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication18;

/**
 *
 * @author camil
 */
public abstract class Pokemon {
 
   protected int numPokedex;
   protected String nombre;
   protected double peso;
   protected String sexo;
   protected int temporada;
   
   protected abstract void atacarPlacaja();
   protected abstract void atacarAraniazo();
   protected abstract void atacarMordisco();
   
}
