/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package helmuntlopez_11092025;

/**
 *
 * @author UFG
 */
public class Main {

    
    
    /**
     * @param args the command line arguments
     */
    
    public static int horasEnUnDia = 24;
    public static int segundosEnUnaHora = 3600;
    public static int SegundosEnUnMinuto = 60;
    
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        int SegundosTotales = 91111;
        
        int dias = calcularDias(SegundosTotales);
        int segundosRestantesDespuesDeExtraerDias = obtenerSegundosRestantesDespuesDeExtraerDias(SegundosTotales);
        
        int horas = calcularHoras(segundosRestantesDespuesDeExtraerDias);
        int SegundosRestantesDespuesDeExtraerHoras = obtenerSegundosRestantesDespuesDeExtraerHoras(segundosRestantesDespuesDeExtraerDias);
        
        int minutos = calcularMinutos(SegundosRestantesDespuesDeExtraerHoras);
        int segundosFinales = obtenerSegundosRestantesDespuesDeExtraerMinutos(SegundosRestantesDespuesDeExtraerHoras);
        
        System.out.println("Usted ha solicitado calcular los dias, horas, minutos y segundos a partir del numero mayor 86400");
        System.out.println("usted ha indicado el valor actual desegundos como:"+SegundosTotales);
        System.out.println("Dias: "+dias);
        System.out.println("horas: "+horas);
        System.out.println("minutos"+minutos);
        System.out.println("segundos: "+segundosFinales);
        
    }
    
    
    
    
    public static int calcularDias(int SegundosTotales){
        return SegundosTotales/(Main.horasEnUnDia*Main.segundosEnUnaHora);
    }
    
    public static int obtenerSegundosRestantesDespuesDeExtraerDias(int SegundosTotales){
     return SegundosTotales % (Main.horasEnUnDia*Main.segundosEnUnaHora);
}
    
public static int calcularHoras(int segundosRestantes){
    return segundosRestantes/Main.segundosEnUnaHora;
}

public static int obtenerSegundosRestantesDespuesDeExtraerHoras(int segundosRestantes){
    return segundosRestantes % Main.segundosEnUnaHora;
}

public static int calcularMinutos(int segundosRestantes){
    return segundosRestantes/Main.SegundosEnUnMinuto;
}

public static int obtenerSegundosRestantesDespuesDeExtraerMinutos(int segundosRestantes){
    return segundosRestantes % Main.SegundosEnUnMinuto;
}


}

