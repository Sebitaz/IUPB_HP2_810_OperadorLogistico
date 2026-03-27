package modelos;

import java.text.DecimalFormat;

public class Terrestre extends Envio {

    private double tarifaKM;
    private double recargoKG;

    public Terrestre(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);

        this.tarifaKM = 1500;
        this.recargoKG = 2000;
    }

    @Override
    public double calcularTarifa(double distancia, double peso){

        double costo = (distancia * tarifaKM) + (peso * recargoKG);

        return costo;

    }

    @Override
    public String[] getDatos() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return new String[] {
                "Terrestre",
                getCodigo(),
                getCliente(),
                df.format(getPeso()),
                df.format(getDistancia()),
                df.format(calcularTarifa(getDistancia(), getPeso())),
        };
    }

}
