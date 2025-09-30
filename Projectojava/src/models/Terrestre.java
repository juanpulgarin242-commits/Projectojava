package models;

public class Terrestre extends Envio {
    public Terrestre(int codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        // Tarifa base por Km ($1500) + Recargo por Kg ($2000)
        return getPeso() * 2000 + getDistancia() * 1500;
    }

    @Override
    public String getTipo() {
        return "Terrestre";
    }
}