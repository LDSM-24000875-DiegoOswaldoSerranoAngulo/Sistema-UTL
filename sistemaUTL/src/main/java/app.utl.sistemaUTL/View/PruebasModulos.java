package app.utl.sistemaUTL.View;

import app.utl.sistemaUTL.DOA.CampusDAO;
import app.utl.sistemaUTL.DOA.ModalidadDAO;
import app.utl.sistemaUTL.Service.*;

import java.math.BigDecimal;
import java.util.Scanner;

public class PruebasModulos {
    private static final Scanner sc = new Scanner(System.in);

    // Instancias de tus Services
    private static final CursoAdmisionService cursoService = new CursoAdmisionService();
    private static final PagoService pagoService = new PagoService();
    private static final ExamenDiagnosticoService examenService = new ExamenDiagnosticoService();
    private static final ExpedInicialService expedService = new ExpedInicialService();
    private static final GrupoService grupoService = new GrupoService();
    private static final ClaseService claseService = new ClaseService();
    private static final HorarioClaseService horarioService = new HorarioClaseService();

    public static void main(String[] args) {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n==========================================");
            System.out.println("      SISTEMA UTL - PRUEBAS DE CONSOLA    ");
            System.out.println("==========================================");
            System.out.println("1. Probar Catálogos Base (Campus/Modalidad)");
            System.out.println("2. Módulo Admisión (Curso, Pago, Examen, Expediente)");
            System.out.println("3. Módulo Académico (Grupo, Clase, Horario)");
            System.out.println("4. Listar todos los registros de las 7 tablas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1 -> probarCatalogos();
                    case 2 -> menuAdmision();
                    case 3 -> menuAcademico();
                    case 4 -> listarTodo();
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.err.println("[Consola] Por favor ingresa un número válido.");
            } catch (Exception e) {
                // Atrapa errores de [Java] y SIGNAL SQLSTATE de MySQL
                System.err.println("ERROR CAPTURADO: " + e.getMessage());
            }
        }
    }

    private static void probarCatalogos() throws Exception {
        CampusDAO campusDAO = new CampusDAO();
        ModalidadDAO modalidadDAO = new ModalidadDAO();
        System.out.println("\n--- CAMPUS ---");
        campusDAO.listar().forEach(System.out::println);
        System.out.println("\n--- MODALIDADES ---");
        modalidadDAO.listar().forEach(System.out::println);
    }

    private static void menuAdmision() throws Exception {
        System.out.println("\n--- MÓDULO ADMISIÓN ---");
        System.out.println("1. Registrar Curso de Admisión");
        System.out.println("2. Registrar Pago");
        System.out.println("3. Registrar Examen Diagnóstico");
        System.out.println("4. Registrar Expediente Inicial");
        System.out.print("Opción: ");
        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("Tipo (Propedeutico / Nivelacion): ");
                String tipo = sc.nextLine();
                System.out.print("Fecha Inicio (YYYY-MM-DD): ");
                String inicio = sc.nextLine();
                System.out.print("Fecha Fin (YYYY-MM-DD): ");
                String fin = sc.nextLine();
                System.out.print("ID Materia: ");
                int idMat = Integer.parseInt(sc.nextLine());
                System.out.print("ID Profesor: ");
                int idProf = Integer.parseInt(sc.nextLine());
                System.out.print("ID Aula: ");
                int idAula = Integer.parseInt(sc.nextLine());
                System.out.print("ID Periodo: ");
                int idPer = Integer.parseInt(sc.nextLine());

                int id = cursoService.guardar(tipo, inicio, fin, idMat, idProf, idAula, idPer);
                System.out.println("Curso guardado con ID: " + id);
            }
            case 2 -> {
                System.out.print("Tipo Pago (Ficha / Nivelacion / Inscripcion): ");
                String tipo = sc.nextLine();
                System.out.print("Monto: ");
                BigDecimal monto = new BigDecimal(sc.nextLine());
                System.out.print("Referencia Bancaria: ");
                String ref = sc.nextLine();
                System.out.print("Estatus (Pendiente / Pagado / Cancelado): ");
                String est = sc.nextLine();
                System.out.print("Fecha Pago (YYYY-MM-DD o Enter si es Pendiente): ");
                String fecha = sc.nextLine();
                System.out.print("ID Aspirante: ");
                int idAsp = Integer.parseInt(sc.nextLine());
                System.out.print("ID Guía Estudio (0 si no aplica): ");
                int guia = Integer.parseInt(sc.nextLine());
                System.out.print("ID Curso Admisión (0 si no aplica): ");
                int curso = Integer.parseInt(sc.nextLine());

                int id = pagoService.guardar(
                        tipo, monto, ref, est, fecha, idAsp,
                        guia == 0 ? null : guia,
                        curso == 0 ? null : curso
                );
                System.out.println("Pago registrado con ID: " + id);
            }
            case 3 -> {
                System.out.print("Fecha Examen (YYYY-MM-DD): ");
                String fecha = sc.nextLine();
                System.out.print("Hora Inicio (HH:MM): ");
                String hIni = sc.nextLine();
                System.out.print("Hora Fin (HH:MM): ");
                String hFin = sc.nextLine();
                System.out.print("Calificación (Enter si aún no presenta): ");
                String calStr = sc.nextLine();
                BigDecimal cal = calStr.isEmpty() ? null : new BigDecimal(calStr);
                System.out.print("ID Aspirante: ");
                int idAsp = Integer.parseInt(sc.nextLine());
                System.out.print("ID Aula: ");
                int idAula = Integer.parseInt(sc.nextLine());

                int id = examenService.guardar(fecha, hIni, hFin, cal, idAsp, idAula);
                System.out.println("Examen registrado con ID: " + id);
            }
            case 4 -> {
                System.out.print("¿Entregó Acta de Nacimiento? (true/false): ");
                boolean acta = Boolean.parseBoolean(sc.nextLine());
                System.out.print("¿Entregó CURP? (true/false): ");
                boolean curp = Boolean.parseBoolean(sc.nextLine());
                System.out.print("¿Entregó Certificado Bachillerato? (true/false): ");
                boolean cert = Boolean.parseBoolean(sc.nextLine());
                System.out.print("Fecha Revisión (YYYY-MM-DD o Enter): ");
                String fecha = sc.nextLine();
                System.out.print("ID Aspirante: ");
                int idAsp = Integer.parseInt(sc.nextLine());
                System.out.print("ID Administrativo (0 si no aplica): ");
                int admin = Integer.parseInt(sc.nextLine());

                int id = expedService.guardar(acta, curp, cert, fecha, idAsp, admin == 0 ? null : admin);
                System.out.println("Expediente guardado con ID: " + id);
            }
        }
    }

    private static void menuAcademico() throws Exception {
        System.out.println("\n--- MÓDULO ACADÉMICO ---");
        System.out.println("1. Crear Grupo");
        System.out.println("2. Crear Clase");
        System.out.println("3. Asignar Horario a Clase");
        System.out.print("Opción: ");
        int op = Integer.parseInt(sc.nextLine());

        switch (op) {
            case 1 -> {
                System.out.print("Nombre Grupo (Ej. DSM301): ");
                String nombre = sc.nextLine();
                System.out.print("Cuatrimestre (1-12): ");
                int cuatri = Integer.parseInt(sc.nextLine());
                System.out.print("ID Carrera: ");
                int idCarrera = Integer.parseInt(sc.nextLine());
                System.out.print("ID Periodo: ");
                int idPeriodo = Integer.parseInt(sc.nextLine());

                int id = grupoService.guardar(nombre, cuatri, idCarrera, idPeriodo);
                System.out.println("Grupo creado con ID: " + id);
            }
            case 2 -> {
                System.out.print("ID Grupo: ");
                int idGrupo = Integer.parseInt(sc.nextLine());
                System.out.print("ID Materia: ");
                int idMateria = Integer.parseInt(sc.nextLine());
                System.out.print("ID Profesor: ");
                int idProfesor = Integer.parseInt(sc.nextLine());

                int id = claseService.guardar(idGrupo, idMateria, idProfesor);
                System.out.println("Clase creada con ID: " + id);
            }
            case 3 -> {
                System.out.print("ID Clase: ");
                int idClase = Integer.parseInt(sc.nextLine());
                System.out.print("ID Aula: ");
                int idAula = Integer.parseInt(sc.nextLine());
                System.out.print("Día (Lunes, Martes, Miercoles, Jueves, Viernes, Sabado): ");
                String dia = sc.nextLine();
                System.out.print("Hora Inicio (HH:MM): ");
                String hIni = sc.nextLine();
                System.out.print("Hora Fin (HH:MM): ");
                String hFin = sc.nextLine();

                int id = horarioService.guardar(idClase, idAula, dia, hIni, hFin);
                System.out.println("Horario creado con ID: " + id);
            }
        }
    }

    private static void listarTodo() throws Exception {
        System.out.println("\n=== CURSOS DE ADMISIÓN ===");
        cursoService.listar().forEach(System.out::println);

        System.out.println("\n=== PAGOS ===");
        pagoService.listar().forEach(System.out::println);

        System.out.println("\n=== EXÁMENES DIAGNÓSTICO ===");
        examenService.listar().forEach(System.out::println);

        System.out.println("\n=== EXPEDIENTES INICIALES ===");
        expedService.listar().forEach(System.out::println);

        System.out.println("\n=== GRUPOS ===");
        grupoService.listar().forEach(System.out::println);

        System.out.println("\n=== CLASES ===");
        claseService.listar().forEach(System.out::println);

        System.out.println("\n=== HORARIOS DE CLASE ===");
        horarioService.listar().forEach(System.out::println);
    }
}