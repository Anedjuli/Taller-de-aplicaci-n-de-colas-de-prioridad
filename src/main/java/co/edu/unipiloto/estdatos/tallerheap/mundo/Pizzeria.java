package co.edu.unipiloto.estdatos.tallerheap.mundo;
import java.util.ArrayList;


public class Pizzeria 
{
    public static final String RECIBIR_PEDIDO = "RECIBIR";
    public static final String ATENDER_PEDIDO = "ATENDER";
    public static final String DESPACHAR_PEDIDO = "DESPACHAR";

    private Heap<Pedido> pedidosRecibidos; // max-heap
    private Heap<Pedido> pedidosDespacho;  // min-heap

    public Pizzeria()
    {
        pedidosRecibidos = new Heap<>(true);
        pedidosDespacho = new Heap<>(false);
    }

    public void agregarPedido(String nombre, double precio, int cercania)
    {
        Pedido p = new Pedido(nombre, precio, cercania);
        pedidosRecibidos.add(p);
    }

    public Pedido atenderPedido()
    {
        if (pedidosRecibidos.isEmpty())
            return null;

        Pedido p = pedidosRecibidos.poll();
        pedidosDespacho.add(p);
        return p;
    }

    public Pedido despacharPedido()
    {
        if (pedidosDespacho.isEmpty())
            return null;

        return pedidosDespacho.poll();
    }

    public ArrayList<Pedido> pedidosRecibidosList()
    {
        return pedidosRecibidos.toList();
    }

    public ArrayList<Pedido> colaDespachosList()
    {
        return pedidosDespacho.toList();
    }
}