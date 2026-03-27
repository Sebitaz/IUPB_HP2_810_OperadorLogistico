package modelos;

import java.text.DecimalFormat;

public class Aereo extends Envio {

    private double tarifaKM;
    private double recargoKG;

    public Aereo(String codigo, String cliente, double peso, double distancia) {
        super(codigo, cliente, peso, distancia);

        this.tarifaKM = 5000;
        this.recargoKG = 4000;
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
                "Aereo",
                getCodigo(),
                getCliente(),
                df.format(getPeso()),
                df.format(getDistancia()),
                df.format(calcularTarifa(getDistancia(), getPeso())),
        };
    }
}
