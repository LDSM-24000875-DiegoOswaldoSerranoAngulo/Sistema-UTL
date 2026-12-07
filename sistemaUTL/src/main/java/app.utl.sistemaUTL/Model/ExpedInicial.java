package app.utl.sistemaUTL.Model;

import java.sql.Date;

public class ExpedInicial {
    private int idExpedInicial;
    private boolean actaNacimiento;
    private boolean curp;
    private boolean certificadoBachillerato;
    private String estatus;
    private Date fechaRevision;
    private int idAspirante;
    private Integer idAdministrativo;

    public ExpedInicial() {}

    public ExpedInicial(int idExpedInicial, boolean actaNacimiento, boolean curp, boolean certificadoBachillerato,
                        String estatus, Date fechaRevision, int idAspirante, Integer idAdministrativo) {
        this.idExpedInicial = idExpedInicial;
        this.actaNacimiento = actaNacimiento;
        this.curp = curp;
        this.certificadoBachillerato = certificadoBachillerato;
        this.estatus = estatus;
        this.fechaRevision = fechaRevision;
        this.idAspirante = idAspirante;
        this.idAdministrativo = idAdministrativo;
    }

    public int getIdExpedInicial() { return idExpedInicial; }
    public void setIdExpedInicial(int idExpedInicial) { this.idExpedInicial = idExpedInicial; }

    public boolean isActaNacimiento() { return actaNacimiento; }
    public void setActaNacimiento(boolean actaNacimiento) { this.actaNacimiento = actaNacimiento; }

    public boolean isCurp() { return curp; }
    public void setCurp(boolean curp) { this.curp = curp; }

    public boolean isCertificadoBachillerato() { return certificadoBachillerato; }
    public void setCertificadoBachillerato(boolean certificadoBachillerato) { this.certificadoBachillerato = certificadoBachillerato; }

    public String getEstatus() { return estatus; }
    public void setEstatus(String estatus) { this.estatus = estatus; }

    public Date getFechaRevision() { return fechaRevision; }
    public void setFechaRevision(Date fechaRevision) { this.fechaRevision = fechaRevision; }

    public int getIdAspirante() { return idAspirante; }
    public void setIdAspirante(int idAspirante) { this.idAspirante = idAspirante; }

    public Integer getIdAdministrativo() { return idAdministrativo; }
    public void setIdAdministrativo(Integer idAdministrativo) { this.idAdministrativo = idAdministrativo; }

    @Override
    public String toString() {
        return "Expediente #" + idExpedInicial + " (" + estatus + ")";
    }
}