package Cine;

public class Sala {
    int Id;
    String tipoSala;
    int Capacidad;
    int AsientosOcupados;

    public Sala() {
    }

    public Sala(int id, String tipoSala, int capacidad, int asientosOcupados) {
        Id = id;
        this.tipoSala = tipoSala;
        Capacidad = capacidad;
        AsientosOcupados = asientosOcupados;
    }

public void EstadoSala(){
    System.out.println("sala :"+Id+" tipo de sala: "+tipoSala+" con aforo: "+Capacidad+" con asientos ocupados: "+AsientosOcupados);
}


    public boolean AsienOcupados(int entradas) {
        if (entradas<= Capacidad -AsientosOcupados){
            AsientosOcupados+=entradas;
            return true;
        }else{
            System.out.println("Error");
            return false;
        }

    }
}
