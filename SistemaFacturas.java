package sistemafacturas;

import javax.swing.*;
import java.io.*;

public class SistemaFacturas {

    public static void main(String[] args) {

        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "MENU\n"
                    + "1. Registrar factura\n"
                    + "2. Consultar factura\n"
                    + "3. Mostrar facturas\n"
                    + "4. Salir"));

            switch (opcion) {

                case 1:
                    registrarFactura();
                    break;

                case 2:
                    consultarFactura();
                    break;

                case 3:
                    mostrarFacturas();
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null,"Saliendo...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,"Opción incorrecta");

            }

        } while(opcion != 4);

    }

    public static void registrarFactura() {

        try {

            FileWriter fw = new FileWriter("facturas.txt", true);
            PrintWriter pw = new PrintWriter(fw);

            String numero = JOptionPane.showInputDialog("Número de factura:");
            String cliente = JOptionPane.showInputDialog("Cliente:");
            String monto = JOptionPane.showInputDialog("Monto:");

            pw.println(numero + "," + cliente + "," + monto);

            pw.close();

            JOptionPane.showMessageDialog(null,"Factura registrada");

        } catch(Exception e) {
            JOptionPane.showMessageDialog(null,"Error al guardar");
        }

    }

    public static void consultarFactura() {

        String buscar = JOptionPane.showInputDialog("Ingrese número de factura:");

        boolean encontrado = false;

        try {

            BufferedReader br = new BufferedReader(new FileReader("facturas.txt"));
            String linea;

            while((linea = br.readLine()) != null) {

                String datos[] = linea.split(",");

                if(datos[0].equals(buscar)) {

                    JOptionPane.showMessageDialog(null,
                            "Factura: " + datos[0] +
                            "\nCliente: " + datos[1] +
                            "\nMonto: " + datos[2]);

                    encontrado = true;
                    break;
                }
            }

            br.close();

            if(!encontrado) {
                JOptionPane.showMessageDialog(null,"Factura no se encuentra registrada");
            }

        } catch(Exception e) {
            JOptionPane.showMessageDialog(null,"Error al buscar");
        }

    }

    public static void mostrarFacturas() {

        try {

            BufferedReader br = new BufferedReader(new FileReader("facturas.txt"));
            String linea;
            String datos = "";

            while((linea = br.readLine()) != null) {
                datos += linea + "\n";
            }

            br.close();

            JOptionPane.showMessageDialog(null, datos);

        } catch(Exception e) {
            JOptionPane.showMessageDialog(null,"No hay facturas registradas");
        }

    }

}