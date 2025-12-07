package Cafeteria;

public class Pedido {
 int id;
 Producto producto;
 int cantComprada;
 boolean entrega=false;

    public Pedido() {
    }

<<<<<<< HEAD
    public Pedido(int id, Producto producto, int cantComprada) {
=======
    public Pedido(int id, Producto producto, int cantComprada, boolean entrega) {
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
        this.id = id;
        this.producto = producto;
        this.cantComprada = cantComprada;

    }

    public  void EntregaPedido() {
    if(!this.entrega){
        System.out.println("Su pedido con identificador: "+id+ " contenido : "+producto);
        producto.cantVendiad+=cantComprada;
        entrega=true;
    }else{
        System.out.println("Su producto ya fue entregado");
    }
    }

<<<<<<< HEAD
    public  int total(Producto producto, int cantComprada) {
        int Total= this.producto.precio*cantComprada;
        System.out.println("El total de su compra fue: "+Total+" Compra: "+ this.producto +" : "+cantComprada);
        return Total;
    }


=======
    public  int total(Producto producto,int cantComprada) {
        int Total= producto.precio*cantComprada;
        System.out.println("El total de su compra fue: "+Total+" Compra: "+producto+" : "+cantComprada);
        return Total;
    }

>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
    public void DetallesPedidos() {
        System.out.println("----------Detalles Del Pedido------------");
        System.out.println("-----------------------------------------");
        System.out.println("Identificador: "+id);
        System.out.println("Producto: "+producto);
        System.out.println("Compra: "+cantComprada+" unidades");
        System.out.println("Estado de la entrega: "+entrega);
    }

}
