package Entidades;

public class Pizza extends Producto implements IVendible {

    private TipoPizza sabor;
    private TamanoPizza tamano;

    public Pizza(String nombre, double precio, Fabricante fabricante, TipoPizza sabor, TamanoPizza tamano) {
        super(nombre, precio, fabricante);
        this.sabor = sabor;
        this.tamano = tamano;
    }

    @Override
    public double getPrecioTotal() {
        double total = this.precio;
        switch (this.tamano) {
            case CHICA:
                total += this.precio * 0.05;
                break;
            case MEDIANA:
                total += this.precio * 0.10;
                break;
            case GRANDE:
                total += this.precio * 0.20;
                break;
        }
        return total;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Pizza)) return false;
        Pizza otro = (Pizza) obj;
        return this.sabor == otro.sabor && this.tamano == otro.tamano;
    }

    @Override
    public String toString() {
        String base = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(base)
          .append(" | Sabor: ").append(this.sabor)
          .append(" | Tamaño: ").append(this.tamano)
          .append(" | Precio Total: ").append(this.getPrecioTotal());
        return sb.toString();
    }
}
