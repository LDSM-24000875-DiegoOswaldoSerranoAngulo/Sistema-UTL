package app.utl.sistemaUTL.Model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

public class Pago {
    private int idPago;
    private String tipoPago;
    private BigDecimal monto;
    private String referenciaBancaria;
    private String estatus;
    private Date fechaPago;
    private int idAspirante;
    private Integer idGuiaEstudio;
    private Integer idCursoAdmision;
    private Timestamp createdAt;

    public Pago() {}

    public Pago(int idPago, String tipoPago, BigDecimal monto, String referenciaBancaria, String estatus,
                Date fechaPago, int idAspirante, Integer idGuiaEstudio, Integer idCursoAdmision,
                Timestamp createdAt) {
        this.idPago = idPago;
        this.tipoPago = tipoPago;
        this.monto = monto;
        this.referenciaBancaria = referenciaBancaria;
        this.estatus = estatus;
        this.fechaPago = fechaPago;
        this.idAspirante = idAspirante;
        this.idGuiaEstudio = idGuiaEstudio;
        this.idCursoAdmision = idCursoAdmision;
        this.createdAt = createdAt;
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public String getTipoPago() { return tipoPago; }
    public void setTipoPago(String tipoPago) { this.tipoPago = tipoPago; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public String getReferenciaBancaria() { return referenciaBancaria; }
    public void setReferenciaBancaria(String referenciaBancaria) { this.referenciaBancaria = referenciaBancaria; }

    public String getEstatus() { return estatus; }
    public void setEstatus(String estatus) { this.estatus = estatus; }

    public Date getFechaPago() { return fechaPago; }
    public void setFechaPago(Date fechaPago) { this.fechaPago = fechaPago; }

    public int getIdAspirante() { return idAspirante; }
    public void setIdAspirante(int idAspirante) { this.idAspirante = idAspirante; }

    public Integer getIdGuiaEstudio() { return idGuiaEstudio; }
    public void setIdGuiaEstudio(Integer idGuiaEstudio) { this.idGuiaEstudio = idGuiaEstudio; }

    public Integer getIdCursoAdmision() { return idCursoAdmision; }
    public void setIdCursoAdmision(Integer idCursoAdmision) { this.idCursoAdmision = idCursoAdmision; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return tipoPago + " - Ref: " + referenciaBancaria + " ($" + monto + ")";
    }
}