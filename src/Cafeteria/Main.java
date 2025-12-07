package Cafeteria;

public class Main {
    public static void main(String[] args) {
        Producto prduct1= new Producto("Cafe",15);
        Producto prduct2= new Producto("Avena",5);
        Producto prduct3= new Producto("Pan",2);
        Producto prduct4= new Producto("Expresso",6);


<<<<<<< HEAD
        Pedido pedido1=new Pedido(1,prduct1,3);
        Pedido pedido2=new Pedido(2,prduct3,1);
        Pedido pedido3=new Pedido(3,prduct4,10);
        Pedido pedido4=new Pedido(4,prduct2,5);
=======
        Pedido pedido1=new Pedido(1,prduct1,3,false);
        Pedido pedido2=new Pedido(2,prduct3,1,true);
        Pedido pedido3=new Pedido(3,prduct4,10,false);
        Pedido pedido4=new Pedido(4,prduct2,5,true);
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf

        Cafeteria cafe=new Cafeteria();
        cafe.nomCafe="bien oscuro cafe";


        cafe.Agregarpedidos( pedido1);
        cafe.Agregarpedidos( pedido2);
        cafe.Agregarpedidos( pedido3);
        cafe.Agregarpedidos( pedido4);

        pedido1.EntregaPedido();
        pedido2.EntregaPedido();
        pedido3.EntregaPedido();
        pedido4.EntregaPedido();

pedido1.DetallesPedidos();
<<<<<<< HEAD
=======
pedido2.DetallesPedidos();
pedido3.DetallesPedidos();
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf
pedido4.DetallesPedidos();

cafe.VentasTotales(pedido1,prduct1);
cafe.VentasTotales(pedido2,prduct3);
cafe.VentasTotales(pedido3,prduct4);
<<<<<<< HEAD
cafe.VentasTotales(pedido4,prduct2);
=======
cafe.VentasTotales(pedido1,prduct2);
>>>>>>> 85b66818ea070ed68c271b852e7cd2e443244ccf

    }

}
