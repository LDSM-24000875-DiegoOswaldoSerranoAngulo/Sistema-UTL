package app.utl.sistemaUTL.DAO;

import java.sql.SQLException;
import java.util.List;

public interface IOperacionesLectura<T> {
    int crear(T entidad) throws SQLException;
    List<T> listar() throws SQLException;
    T obtenerPorId(int id) throws SQLException;
}
