public class GestorEncargos {
    private Encargo[] encargos;
    private int numEncargos;




    public GestorEncargos(int capacidad){
        encargos = new Encargo[capacidad];
        numEncargos = 0;
    }

    public boolean registrar (Encargo e){
        boolean registrado = true;
        if (numEncargos == encargos.length){
            registrado = false;
        }else{
            encargos[numEncargos] = e;
            numEncargos++;
        }
        return registrado;
    }

    public void mostrar(){
        for (int i = 0; i<numEncargos;i++){
            System.out.println(encargos[i]);
        }
    }

    public double totalGeneral(){
        double total= 0;
        for (int i = 0; i< numEncargos;i++ ){
            total = total + encargos[i].total();
        }
        return total;
    }


}
