package app.utl.sistemaUTL.DOA;

import java.sql.SQLException;

public interface IOperacionesCrud<T> extends IOperacionesLectura<T> {
    void actualizar(T entidad) throws SQLException;
    void eliminar(int id) throws SQLException;
}
