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
    @Override
    public  String toString(){
        return "Producto: "+this.nombre;
    }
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
}
