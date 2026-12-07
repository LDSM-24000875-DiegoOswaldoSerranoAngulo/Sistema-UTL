package app.utl.sistemaUTL.Service;

import app.utl.sistemaUTL.DOA.PagoDOA;
import app.utl.sistemaUTL.Model.Pago;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class PagoService {
    private final PagoDOA dao;

    public PagoService() {
        this.dao = new PagoDOA();
    }

    public PagoService(PagoDOA dao) {
        this.dao = dao;
    }

    public int guardar(String tipoPago, BigDecimal monto, String referenciaBancaria, String estatus,
                       String fechaPagoStr, int idAspirante, Integer idGuiaEstudio, Integer idCursoAdmision) throws Exception {
        String estatusLimpio = (estatus == null || estatus.trim().isEmpty()) ? "Pendiente" : estatus.trim();
        Date fechaPago = validar(tipoPago, monto, referenciaBancaria, estatusLimpio, fechaPagoStr, idAspirante, idGuiaEstudio, idCursoAdmision);

        Pago pago = new Pago(
                0, tipoPago.trim(), monto, referenciaBancaria.trim(), estatusLimpio,
                fechaPago, idAspirante, idGuiaEstudio, idCursoAdmision, null
        );
        return dao.crear(pago);
    }

    public List<Pago> listar() throws Exception {
        return dao.listar();
    }

    public Pago obtenerPorId(int id) throws Exception {
        if (id <= 0) throw new Exception("[Java] El ID del pago debe ser mayor a 0.");
        return dao.obtenerPorId(id);
    }

    public void actualizarEstatus(int idPago, String estatus, String fechaPagoStr) throws Exception {
        if (idPago <= 0) throw new Exception("[Java] El ID del pago debe ser mayor a 0.");
        if (estatus == null || (!estatus.trim().equals("Pendiente") && !estatus.trim().equals("Pagado") && !estatus.trim().equals("Cancelado"))) {
            throw new Exception("[Java] El estatus debe ser Pendiente, Pagado o Cancelado.");
        }
        Date fechaPago = parsearFechaOpcional(fechaPagoStr);
        if (estatus.trim().equals("Pagado") && fechaPago == null) {
            throw new Exception("[Java] La fecha de pago es obligatoria cuando el estatus es Pagado.");
        }
        dao.actualizarEstatus(idPago, estatus.trim(), fechaPago);
    }

    private Date validar(String tipoPago, BigDecimal monto, String referencia, String estatus,
                         String fechaPagoStr, int idAspirante, Integer idGuia, Integer idCurso) throws Exception {
        if (tipoPago == null || (!tipoPago.trim().equals("Ficha") && !tipoPago.trim().equals("Nivelacion") && !tipoPago.trim().equals("Inscripcion"))) {
            throw new Exception("[Java] El tipo de pago debe ser Ficha, Nivelacion o Inscripcion.");
        }
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new Exception("[Java] El monto debe ser mayor a 0.");
        }
        if (referencia == null || referencia.trim().isEmpty()) {
            throw new Exception("[Java] La referencia bancaria es obligatoria.");
        }
        if (referencia.trim().length() > 30) {
            throw new Exception("[Java] La referencia bancaria no puede superar los 30 caracteres.");
        }
        if (!estatus.equals("Pendiente") && !estatus.equals("Pagado") && !estatus.equals("Cancelado")) {
            throw new Exception("[Java] El estatus debe ser Pendiente, Pagado o Cancelado.");
        }
        Date fechaPago = parsearFechaOpcional(fechaPagoStr);
        if (estatus.equals("Pagado") && fechaPago == null) {
            throw new Exception("[Java] La fecha de pago es obligatoria cuando el estatus es Pagado.");
        }
        if (idAspirante <= 0) {
            throw new Exception("[Java] Debes seleccionar un aspirante válido.");
        }
        if (idGuia != null && !tipoPago.trim().equals("Ficha")) {
            throw new Exception("[Java] La guía de estudio solo aplica para pagos de tipo Ficha.");
        }
        if (idCurso != null && !tipoPago.trim().equals("Nivelacion")) {
            throw new Exception("[Java] El curso de admisión solo aplica para pagos de tipo Nivelacion.");
        }
        return fechaPago;
    }

    private Date parsearFechaOpcional(String fechaStr) throws Exception {
        if (fechaStr == null || fechaStr.trim().isEmpty()) return null;
        try {
            return Date.valueOf(LocalDate.parse(fechaStr.trim()));
        } catch (DateTimeParseException e) {
            throw new Exception("[Java] Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
    }
}