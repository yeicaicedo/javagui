/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author USUARIO
 */
public class LogicaCalculadora {
    private double resultado;
    
    public LogicaCalculadora(){
        
        this.resultado = 0;
    }
    public double sumar(double a, double b){
        return a+b;
    }
    
    public double restar(double a, double b){
        return a-b;
    }
    
    public double multiplicar(double a, double b){
        return a*b;
    }
    
    public double dividir(double a, double b){
        return a/b;
    }
      
    
}
