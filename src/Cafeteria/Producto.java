package Cafeteria;

public class Producto {
    String nombre;
    int precio;
    int cantVendiad;

    public Producto() {
    }


    public Producto(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
<<<<<<< HEAD
    @Override
    public  String toString(){
        return "Producto: "+this.nombre;
    }
=======

>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
    public void MarcarVenta(String nombre,int cantVendiad) {
        if(cantVendiad>0){
            System.out.println("Usted escogio: "+nombre+cantVendiad+" unidades");

        }else {
            System.out.println("Ingrese una cantidad valida");
        }
    }
    public void MostrarInfo( ){
        System.out.println("Producto: "+nombre+" Precio: "+precio+" Cantidad vendida hasta el momento: "+ cantVendiad);
    }
<<<<<<< HEAD
=======





>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
}
