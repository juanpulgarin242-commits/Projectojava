package models;

public class Fluvial extends Envio {
    public Fluvial(int codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        // Tarifa base por Km ($800) + Recargo por Kg ($1000)
        return getPeso() * 1000 + getDistancia() * 800;
    }

    @Override
    public String getTipo() {
        return "Fluvial";
    }
}