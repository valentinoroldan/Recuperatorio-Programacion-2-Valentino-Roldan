package Entidades;

import java.util.ArrayList;
import java.util.Iterator;

public class Pizzeria implements Iterable<Producto> {

    private String nombre;
    private int capacidad;
    private ArrayList<Producto> productos;

    public Pizzeria(String nombre) {
        this.nombre = nombre;
        this.capacidad = 3;
        this.productos = new ArrayList<>();
    }

    public Pizzeria(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.productos = new ArrayList<>();
    }

    private boolean sonIguales(Producto p) {
        for (Producto prod : this.productos) {
            if (prod.equals(p)) return true;
        }
        return false;
    }

    public void agregar(Producto p) {
        if (this.productos.size() >= this.capacidad) {
            System.out.println("No hay lugar para agregar: " + p.nombre);
            return;
        }
        if (this.sonIguales(p)) {
            System.out.println("El producto ya existe: " + p.nombre);
            return;
        }
        this.productos.add(p);
    }

    private double getPrecioProductos(TipoProducto tipo) {
        double total = 0;
        for (Producto p : this.productos) {
            if ((tipo == TipoProducto.PIZZAS && p instanceof Pizza) ||
                (tipo == TipoProducto.POSTRES && p instanceof Postre) ||
                (tipo == TipoProducto.TODOS)) {
                total += ((IVendible) p).getPrecioTotal();
            }
        }
        return total;
    }

    private double getPrecioDePizzas() {
        return this.getPrecioProductos(TipoProducto.PIZZAS);
    }

    private double getPrecioDePostres() {
        return this.getPrecioProductos(TipoProducto.POSTRES);
    }

    private double getPrecioTotal() {
        return this.getPrecioProductos(TipoProducto.TODOS);
    }

    @Override
    public Iterator<Producto> iterator() {
        return this.productos.iterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pizzeria: ").append(this.nombre).append(" | Capacidad: ").append(this.capacidad).append("\n");
        sb.append("Cantidad de productos: ").append(this.productos.size()).append("\n");
        for (Producto p : this.productos) {
            sb.append(p.toString()).append("\n");
        }
        sb.append("Total Pizzas: ").append(this.getPrecioDePizzas()).append("\n");
        sb.append("Total Postres: ").append(this.getPrecioDePostres()).append("\n");
        sb.append("Total General: ").append(this.getPrecioTotal()).append("\n");
        return sb.toString();
    }
}
