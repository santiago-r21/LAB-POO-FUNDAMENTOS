package Cafeteria;

import java.util.ArrayList;

public class Cafeteria {
    String nomCafe;
    ArrayList<Pedido>pedidos=new ArrayList<>();

    public Cafeteria() {
    }

    public Cafeteria(String nomCafe, ArrayList<Pedido> pedidos) {
        this.nomCafe = nomCafe;
        this.pedidos = pedidos;
    }


    public  void Agregarpedidos(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido agregado");
    }

    public  void MostrarPedidos() {
        for(Pedido pedido:pedidos){
            System.out.println(pedido);
<<<<<<< HEAD

=======
            System.out.println(pedidos);
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
        }
    }

    public  void VentasTotales(Pedido pedido,Producto producto) {
        if(pedido.entrega){
<<<<<<< HEAD
            System.out.println("-------------------");
            System.out.println("Ganancias");
            System.out.println("Ventas totales: "+producto.cantVendiad);
            System.out.println("Total ganancias: "+pedido.total(producto, pedido.cantComprada));
            System.out.println("-------------------");
=======
            System.out.println("Ganancias");
            System.out.println("Ventas totales: "+producto.cantVendiad);
            System.out.println("Total ganancias: "+pedido.total(producto, pedido.cantComprada));
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
        }else{
            System.out.println("No se ha entregado el pedido");
        }
    }

}
