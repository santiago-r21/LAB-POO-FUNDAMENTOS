package Cine;

public class Reserva {
    Pelicula pelicula;
    Sala sala;
    String nombre;

    public Reserva() {
    }

    public Reserva(Pelicula pelicula, Sala tiposala, String nombre) {
        this.pelicula = pelicula;
        this.sala = tiposala;
        this.nombre = nombre;
    }



    public void ProcesarReserva(int venta ,int entradas){
        boolean estpeli= pelicula.VenderEntrada(venta);
        boolean estasi= sala.AsienOcupados(entradas);
        if(estpeli && estasi){
            System.out.println("Su reserva esta en proceso");
            System.out.println("__________________");
            System.out.println("Reservo "+venta+" entradas ");
            System.out.println("Cmpro "+entradas+" asientos");

            System.out.println("__________________");
            pelicula.MostrarInfo();
            sala.EstadoSala();
        }else{
            System.out.println("Fallo la reserva");
        }
    }
    public void MostrarInfoReser(){
        System.out.println("Pelicula "+ pelicula.Titulo+" en sala: "+sala.tipoSala+" la persona: "+nombre);
    }
}
