
package logica;

public class Procesos {

    public void calcularSueldoNuevo(Operario op){

        double sueldo = op.getSueldo();
        int antiguedad = op.getAntiguedad();
        double aumento = 0;

        if(sueldo < 500 && antiguedad >= 10){
            aumento = 0.20;
        }
        else if(sueldo < 500 && antiguedad < 10){
            aumento = 0.05;
        }
        else{
            aumento = 0;
        }

        double sueldoNuevo = sueldo + (sueldo * aumento);

        op.setAumento(aumento * 100);
        op.setSueldoNuevo(sueldoNuevo);
    }
}
