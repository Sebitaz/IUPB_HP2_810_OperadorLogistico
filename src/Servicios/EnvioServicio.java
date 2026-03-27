package Servicios;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelos.Aereo;
import modelos.Envio;
import modelos.Maritimo;
import modelos.Terrestre;
import modelos.TipoEnvio;

public class EnvioServicio {

    private static String[] encabezados = new String[] { "Tipo", "Codigo", "Cliente", "Peso", "Distancia", "Costo" };
    private static List<Envio> envios = new ArrayList<>();

    public static String[] getEncabezados() {
        return encabezados;
    }

    public static void mostrar(JTable tblEnvios) {
        String[][] datos = new String[envios.size()][encabezados.length];
        int fila = 0;
        for (Envio envio : envios) {
            var datosEnvio = envio.getDatos();
            int columna = 0;
            for (String dato : datosEnvio) {
                datos[fila][columna] = dato;
                columna++;
            }
            fila++;
        }

        DefaultTableModel dtm = new DefaultTableModel(datos, EnvioServicio.getEncabezados());
        tblEnvios.setModel(dtm);
    }

    public static Envio agregar(TipoEnvio tipo, String codigo, String cliente, double peso, double distancia) 
    {Envio envio = null;

        switch (tipo) {
            case Terrestre:
                envio = new Terrestre(codigo, cliente, peso, distancia);
                break;
            case Aereo:
                envio = new Aereo(codigo, cliente, peso, distancia);
                break;
            case Maritimo:
                envio = new Maritimo(codigo, cliente, peso, distancia);
        }
        envios.add(envio);
        return envio;
    }

    public static void eliminar(int indice) {
        if (indice >= 0 && indice < envios.size()) {
            envios.remove(indice);
        }
    }

}
