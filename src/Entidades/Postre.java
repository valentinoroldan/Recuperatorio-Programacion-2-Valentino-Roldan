package Entidades;

public class Postre extends Producto implements IVendible {

    private TipoPostre tipoPostre;

    public Postre(String nombre, double precio, Fabricante fabricante, TipoPostre tipoPostre) {
        super(nombre, precio, fabricante);
        this.tipoPostre = tipoPostre;
    }

    public Postre(String nombre, double precio, String nombreFabricante, String ciudadFabricante, int antiguedadFabricante, TipoPostre tipoPostre) {
        super(nombre, precio, nombreFabricante, ciudadFabricante, antiguedadFabricante);
        this.tipoPostre = tipoPostre;
    }

    @Override
    public double getPrecioTotal() {
        double total = this.precio;
        switch (this.tipoPostre) {
            case TIRAMISU:
                total += this.precio * 0.20;
                break;
            case HELADO:
                total += this.precio * 0.15;
                break;
            case FLAN:
                total += this.precio * 0.10;
                break;
        }
        return total;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Postre)) return false;
        Postre otro = (Postre) obj;
        return this.tipoPostre == otro.tipoPostre;
    }

    @Override
    public String toString() {
        String base = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(base)
          .append(" | Tipo Postre: ").append(this.tipoPostre)
          .append(" | Precio Total: ").append(this.getPrecioTotal());
        return sb.toString();
    }
}
