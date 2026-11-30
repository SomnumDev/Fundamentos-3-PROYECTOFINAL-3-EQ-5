import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

public class SimuladorBancario {

    static double saldo = 1000;
    static int siguienteId = 1;

    static ArrayList<Operacion> historial = new ArrayList<>();
    static ArrayDeque<Operacion> pendientes = new ArrayDeque<>();
    static ArrayDeque<Operacion> procesadas = new ArrayDeque<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SIMULADOR BANCARIO ===");
            System.out.println("1. Registrar deposito");
            System.out.println("2. Registrar retiro");
            System.out.println("3. Procesar siguiente operacion");
            System.out.println("4. Ver operaciones pendientes");
            System.out.println("5. Ver historial");
            System.out.println("6. Consultar saldo");
            System.out.println("7. Deshacer ultima operacion procesada");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto del deposito: ");
                    registrar("Deposito", sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Monto del retiro: ");
                    registrar("Retiro", sc.nextDouble());
                    break;
                case 3:
                    procesar();
                    break;
                case 4:
                    verPendientes();
                    break;
                case 5:
                    verHistorial();
                    break;
                case 6:
                    System.out.println("Saldo disponible: $" + saldo);
                    break;
                case 7:
                    deshacer();
                    break;
                case 0:
                    System.out.println("Fin del programa");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 0);
    }

    static void registrar(String tipo, double monto) {
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a 0");
            return;
        }
        Operacion op = new Operacion(siguienteId, tipo, monto);
        siguienteId++;
        historial.add(op);
        pendientes.offer(op);
        System.out.println("Registrada: " + op);
    }

    static void procesar() {
        if (pendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes");
            return;
        }
        Operacion op = pendientes.poll();

        if (op.tipo.equals("Deposito")) {
            saldo = saldo + op.monto;
            op.estado = "Procesada";
            procesadas.push(op);
            System.out.println("Deposito realizado. Saldo: $" + saldo);
        } else if (op.monto <= saldo) {
            saldo = saldo - op.monto;
            op.estado = "Procesada";
            procesadas.push(op);
            System.out.println("Retiro realizado. Saldo: $" + saldo);
        } else {
            op.estado = "Rechazada";
            System.out.println("Retiro rechazado por fondos insuficientes. Saldo: $" + saldo);
        }
    }

    static void deshacer() {
        if (procesadas.isEmpty()) {
            System.out.println("No hay operaciones para deshacer");
            return;
        }
        Operacion op = procesadas.pop();

        if (op.tipo.equals("Deposito")) {
            saldo = saldo - op.monto;
        } else {
            saldo = saldo + op.monto;
        }
        op.estado = "Deshecha";
        System.out.println("Operacion " + op.id + " deshecha. Saldo: $" + saldo);
    }

    static void verPendientes() {
        if (pendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes");
            return;
        }
        for (Operacion op : pendientes) {
            System.out.println(op);
        }
    }

    static void verHistorial() {
        if (historial.isEmpty()) {
            System.out.println("El historial esta vacio");
            return;
        }
        for (Operacion op : historial) {
            System.out.println(op);
        }
    }
}
