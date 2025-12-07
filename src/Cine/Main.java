package Cine;

public class Main {
    public static void main(String[] args) {
Pelicula pelicula=new Pelicula("Fnaf2","Terror",100,180);
Pelicula pelicula2=new Pelicula("matrix","accion",50,60);
Sala sala=new Sala(5,"3D",20,5);
sala.EstadoSala();
Sala sala2=new Sala(1,"2D",10,1);
sala2.EstadoSala();
Reserva reserva=new Reserva(pelicula,sala,"SAMUEL");
Reserva reserva3=new Reserva(pelicula2,sala2,"Santiago");
reserva.ProcesarReserva(2,6);
reserva3.ProcesarReserva(3,50);
reserva.MostrarInfoReser();
reserva3.MostrarInfoReser();
    }
}