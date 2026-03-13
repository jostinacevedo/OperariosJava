
package data;

import java.util.HashMap;
import logica.Operario;

public class ModeloDatos {

    private HashMap<String,Operario> listaOperarios = new HashMap<>();

    public String registrar(Operario op){

        if(listaOperarios.containsKey(op.getDocumento())){
            return "Operario ya existe";
        }

        listaOperarios.put(op.getDocumento(),op);
        return "Operario registrado";
    }

    public Operario consultar(String documento){
        return listaOperarios.get(documento);
    }

    public void listar(){

        for(Operario op: listaOperarios.values()){
            System.out.println(op);
        }

    }
}
