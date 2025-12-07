package Cine;


public class Pelicula {
    String Titulo;
    String Genero;
    int Entradas=10;
    int Duracion;

    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, int entradas, int duracion) {
        Titulo = titulo;
        Genero = genero;
        Entradas = entradas;
        Duracion = duracion;

    }

    public boolean VenderEntrada(int venta){
        if (venta <= Entradas){
            System.out.println("Transaccion exitosa, se le entregan "+venta);
            Entradas-=venta;
            return true;
        }else {
            System.out.println("Operacion invalida, entradas insuficientes "+venta);
            return false;
        }
    }

    public void MostrarInfo(){
        System.out.println("Pelicula "+ Titulo+" del genero: "+Genero+" con duracion de: "+Duracion+" minutos");
    }

}
