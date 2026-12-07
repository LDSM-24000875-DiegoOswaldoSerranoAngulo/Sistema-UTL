package app.utl.sistemaUTL.View;

import app.utl.sistemaUTL.DAO.CampusDAO;
import app.utl.sistemaUTL.DAO.ModalidadDAO;
import app.utl.sistemaUTL.Service.MateriaService;
import app.utl.sistemaUTL.Service.PeriodoEscolarService;
import app.utl.sistemaUTL.Service.PlanEstudioService;

public class Main {
    public static void main(String[] args) {
        CampusDAO campusDAO = new CampusDAO();
        ModalidadDAO modalidadDAO = new ModalidadDAO();
        PeriodoEscolarService periodoService = new PeriodoEscolarService();
        MateriaService materiaService = new MateriaService();
        PlanEstudioService planService = new PlanEstudioService();

        try {
            System.out.println("=== CATÁLOGOS ESTÁTICOS UTL ===");
            campusDAO.listar().forEach(System.out::println);
            modalidadDAO.listar().forEach(System.out::println);

            System.out.println("\n=== PRUEBA DE ALTAS VÁLIDAS ===");
            periodoService.guardar("Sep-Dic 2026", "2026-09-01", "2026-12-18");
            materiaService.guardar("Bases de Datos para Aplicaciones", "Especialidad");
            planService.guardar("TSU en Desarrollo de Software Multiplataforma 2024", "2024");

            System.out.println("\n=== LISTADOS ACTUALES ===");
            periodoService.listar().forEach(System.out::println);
            materiaService.listar().forEach(System.out::println);
            planService.listar().forEach(System.out::println);

        } catch (Exception e) {
            // Atrapa tanto los errores de [Java] como los de SIGNAL SQLSTATE de MySQL
            System.err.println("ERROR CAPTURADO: " + e.getMessage());
        }
    }
}