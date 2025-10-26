package com.imperiopadel;

import com.imperiopadel.dao.InscripcionDAO;
import com.imperiopadel.dao.SocioDAO;
import com.imperiopadel.dao.TorneoDAO;
import com.imperiopadel.model.Socio;
import com.imperiopadel.model.Torneo;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {

    static final Scanner sc = new Scanner(System.in);
    static final SocioDAO socioDAO = new SocioDAO();
    static final TorneoDAO torneoDAO = new TorneoDAO();
    static final InscripcionDAO inscripcionDAO = new InscripcionDAO();

    public static void main(String[] args) {
        try {
            loopPrincipal();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }

    // ======== MENÚ PRINCIPAL ========
    static void loopPrincipal() throws Exception {
        while (true) {
            System.out.println("\n===== IMPERIO PÁDEL =====");
            System.out.println("1) Ingresar como Usuario");
            System.out.println("2) Ingresar como Administrador");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> loginUsuario();
                case "2" -> menuAdmin();
                case "0" -> { System.out.println("¡Hasta luego!"); return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    // ======== USUARIO ========
    static void loginUsuario() throws Exception {
        System.out.print("Ingrese su ID de socio: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }

        int socioId;
        try { socioId = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        Socio s = socioDAO.obtenerPorId(socioId);
        if (s == null) {
            System.out.println("No existe un socio con ese ID.");
            return;
        }
        menuUsuario(s);
    }

    static void menuUsuario(Socio socio) throws Exception {
        while (true) {
            System.out.println("\n===== USUARIO: " + socio.mostrarIdentificacion() + " =====");
            System.out.println("1) Ver turnos disponibles (opcional)");
            System.out.println("2) Reservar turno (opcional)");
            System.out.println("3) Cancelar turno (opcional)");
            System.out.println("4) Ver estado de mi cuota");
            System.out.println("5) Ver torneos disponibles");
            System.out.println("6) Inscribirme en un torneo");
            System.out.println("7) Darme de baja de un torneo");
            System.out.println("8) Mis torneos");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "4" -> System.out.println("Estado de cuota: " + socio.getEstadoCuota());
                case "5" -> listarTorneos();
                case "6" -> inscribirseTorneo(socio.getId());
                case "7" -> darseBajaTorneo(socio.getId());
                case "8" -> misTorneos(socio.getId());
                case "1","2","3" -> System.out.println("(placeholder) Próximamente...");
                case "0" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    static void listarTorneos() throws Exception {
        listarTorneosConEncabezado(torneoDAO.listar());
    }

    static void inscribirseTorneo(int socioId) throws Exception {
        listarTorneos();
        System.out.print("Ingrese ID de torneo para inscribirse: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }

        int torneoId;
        try { torneoId = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        if (!torneoDAO.existe(torneoId)) { System.out.println("Torneo inexistente."); return; }
        if (inscripcionDAO.inscribir(socioId, torneoId))
            System.out.println("Inscripción realizada.");
        else
            System.out.println("Ya estabas inscripto en ese torneo.");
    }

    static void darseBajaTorneo(int socioId) throws Exception {
        misTorneos(socioId);
        System.out.print("Ingrese ID de torneo para darse de baja: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }

        int torneoId;
        try { torneoId = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        if (inscripcionDAO.desinscribir(socioId, torneoId))
            System.out.println("Baja realizada.");
        else
            System.out.println("No estabas inscripto en ese torneo.");
    }

    static void misTorneos(int socioId) throws Exception {
        var list = inscripcionDAO.torneosDeSocio(socioId);
        if (list.isEmpty()) System.out.println("No tienes inscripciones.");
        else listarTorneosConEncabezado(list);
    }

    // ======== ENCABEZADO SOCIOS ========
    static void imprimirEncabezadoSocios() {
        System.out.printf("%-4s %-15s %-15s %-14s %-25s %-12s%n",
                "ID", "Nombre", "Apellido", "Teléfono", "Mail", "Cuota");
        System.out.println("-------------------------------------------------------------------------------");
    }

    static void listarSociosConEncabezado(List<Socio> socios) {
        if (socios == null || socios.isEmpty()) {
            System.out.println("No hay socios para mostrar.");
            return;
        }
        imprimirEncabezadoSocios();
        for (Socio s : socios) {
            System.out.printf("%-4d %-15s %-15s %-14s %-25s %-12s%n",
                    s.getId(), s.getNombre(), s.getApellido(), s.getTelefono(), s.getMail(), s.getEstadoCuota());
        }
    }

    // ======== ENCABEZADO TORNEOS ========
    static void imprimirEncabezadoTorneos() {
        System.out.printf("%-4s %-25s %-15s %-12s %-12s%n",
                "ID", "Nombre", "Tipo", "Fecha", "Categoría");
        System.out.println("-------------------------------------------------------------------");
    }

    static void listarTorneosConEncabezado(List<Torneo> torneos) {
        if (torneos == null || torneos.isEmpty()) {
            System.out.println("No hay torneos para mostrar.");
            return;
        }
        imprimirEncabezadoTorneos();
        for (Torneo t : torneos) {
            System.out.printf("%-4d %-25s %-15s %-12s %-12s%n",
                    t.getId(), t.getNombre(), t.getTipo(), t.getFecha(), t.getCategoria());
        }
    }

    // ======== ADMINISTRADOR ========
    static void menuAdmin() throws Exception {
        while (true) {
            System.out.println("\n===== ADMINISTRADOR =====");
            System.out.println("1) Listar socios");
            System.out.println("2) Actualizar estado de cuota de socio");
            System.out.println("3) Crear torneo");
            System.out.println("4) Eliminar torneo");
            System.out.println("5) Listar torneos");
            System.out.println("6) Dar de alta socio");
            System.out.println("7) Dar de baja socio");
            System.out.println("8) Buscar socio por nombre/apellido");
            System.out.println("0) Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1" -> listarSociosConEncabezado(socioDAO.listarTodos());
                case "2" -> actualizarCuota();
                case "3" -> crearTorneo();
                case "4" -> eliminarTorneo();
                case "5" -> listarTorneos();
                case "6" -> altaSocio();
                case "7" -> bajaSocio();
                case "8" -> buscarSocio();
                case "0" -> { return; }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    static void buscarSocio() throws Exception {
        System.out.print("Ingrese nombre o apellido a buscar: ");
        String n = sc.nextLine().trim();
        var list = socioDAO.buscarPorNombre(n);
        listarSociosConEncabezado(list);
    }

    static void actualizarCuota() throws Exception {
        System.out.print("ID de socio: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }
        int id;
        try { id = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        System.out.print("Nuevo estado (al día / pendiente): ");
        String nuevo = sc.nextLine().trim();
        if (nuevo.isEmpty()) { System.out.println("Estado inválido."); return; }

        boolean ok = socioDAO.actualizarEstadoCuota(id, nuevo);
        System.out.println(ok ? "Estado actualizado." : "No se encontró el socio.");
    }

    static void crearTorneo() throws Exception {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Tipo (Americano/Eliminación/...): ");
        String tipo = sc.nextLine().trim();
        System.out.print("Fecha (YYYY-MM-DD): ");
        String fechaTxt = sc.nextLine().trim();
        System.out.print("Categoría (A/B/Mixto/...): ");
        String cat = sc.nextLine().trim();

        if (nombre.isEmpty() || tipo.isEmpty() || fechaTxt.isEmpty() || cat.isEmpty()) {
            System.out.println("Todos los campos son obligatorios.");
            return;
        }

        LocalDate fecha;
        try { fecha = LocalDate.parse(fechaTxt); }
        catch (Exception e) { System.out.println("Fecha inválida."); return; }

        int id = torneoDAO.crear(new Torneo(nombre, tipo, fecha, cat));
        System.out.println(id > 0 ? "Torneo creado con id #" + id : "No se pudo crear el torneo.");
    }

    static void eliminarTorneo() throws Exception {
        System.out.print("ID de torneo a eliminar: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }

        int id;
        try { id = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        boolean ok = torneoDAO.eliminar(id);
        System.out.println(ok ? "Torneo eliminado." : "No se encontró el torneo.");
    }

    static void altaSocio() throws Exception {
        System.out.println("\n--- Alta de Socio ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Apellido: ");
        String apellido = sc.nextLine().trim();
        System.out.print("Teléfono: ");
        String tel = sc.nextLine().trim();
        System.out.print("Mail: ");
        String mail = sc.nextLine().trim();
        System.out.print("Estado de cuota (al día / pendiente): ");
        String estado = sc.nextLine().trim();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            System.out.println("Nombre y apellido no pueden estar vacíos.");
            return;
        }

        int id = socioDAO.crear(nombre, apellido, tel, mail, estado.isEmpty() ? "al día" : estado);
        System.out.println(id > 0 ? ("Socio creado con id #" + id) : "No se pudo crear el socio.");
    }

    static void bajaSocio() throws Exception {
        System.out.println("\n--- Baja de Socio ---");
        System.out.print("ID de socio a eliminar: ");
        String raw = sc.nextLine().trim();
        if (raw.isEmpty()) { System.out.println("ID inválido."); return; }

        int id;
        try { id = Integer.parseInt(raw); }
        catch (NumberFormatException nfe) { System.out.println("ID inválido."); return; }

        boolean ok = socioDAO.eliminar(id);
        System.out.println(ok ? "Socio eliminado." : "No se pudo eliminar.");
    }
}
