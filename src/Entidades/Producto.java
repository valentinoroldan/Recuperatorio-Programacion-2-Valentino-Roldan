package Entidades;

import java.util.Random;

public abstract class Producto {

    protected Fabricante fabricante;
    protected String nombre;
    protected double precio;
    protected int calorias;
    protected int tiempoPreparacion;
    protected static Random generadorAleatorio;

    static {
        generadorAleatorio = new Random();
    }

    public Producto(String nombre, double precio, Fabricante fabricante) {
        this.nombre = nombre;
        this.precio = precio;
        this.fabricante = fabricante;
        this.calorias = 0;
        this.tiempoPreparacion = 0;
    }

    public Producto(String nombre, double precio, String nombreFabricante, String ciudadFabricante, int antiguedadFabricante) {
        this(nombre, precio, new Fabricante(nombreFabricante, ciudadFabricante, antiguedadFabricante));
    }

    public int getCalorias() {
        if (this.calorias == 0) {
            // valores aleatorios entre 200 y 800 inclusive
            this.calorias = generadorAleatorio.nextInt(601) + 200; // 0..600 + 200
        }
        return this.calorias;
    }

    public int getTiempoPreparacion() {
        if (this.tiempoPreparacion == 0) {
            // valores aleatorios entre 5 y 20 inclusive
            this.tiempoPreparacion = generadorAleatorio.nextInt(16) + 5; // 0..15 + 5
        }
        return this.tiempoPreparacion;
    }

    private static String mostrar(Producto p) {
        if (p == null) return "Producto nulo";
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(p.nombre)
          .append(" | Precio: ").append(p.precio)
          .append(" | Calorias: ").append(p.getCalorias())
          .append(" | Tiempo prep: ").append(p.getTiempoPreparacion())
          .append(" | Fabricante: ").append(p.fabricante.toString());
        return sb.toString();
    }

    public static boolean sonIguales(Producto p1, Producto p2) {
        if (p1 == null || p2 == null) return false;
        return p1.nombre.equals(p2.nombre) && Fabricante.sonIguales(p1.fabricante, p2.fabricante);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Producto)) return false;
        Producto otro = (Producto) obj;
        return this.nombre.equals(otro.nombre) && Fabricante.sonIguales(this.fabricante, otro.fabricante);
    }

    @Override
    public String toString() {
        return mostrar(this);
    }
}
