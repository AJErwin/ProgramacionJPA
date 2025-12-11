package EVelazquez.ProgramacionNCapasNoviembre25.DAO;

import java.sql.CallableStatement;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Colonia;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Direccion;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Estado;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Municipio;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Pais;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Result;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Rol;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.mapstruct.Mapper;

@Repository
public class UsuarioDAOIMplementation implements IUsuario {

    @Autowired
    private JdbcTemplate jdbcTemplate;
/*
    @Override
    public Result Add(Usuario usuario) {
        Result result = new Result();
        try {
            result.Correct = jdbcTemplate.execute("{CALL UsuarioDireccionAdd(?,?,?,?,?,?,?,?,?,?,?,?,?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
                callableStatement.setString(1, usuario.getNombre());
                callableStatement.setString(2, usuario.getApellidoPaterno());
                callableStatement.setString(3, usuario.getApellidoMaterno());
                callableStatement.setString(4, usuario.getEmail());
                callableStatement.setString(5, usuario.getPassword());
                callableStatement.setString(6, usuario.getFechaNacimiento() != null ? usuario.getFechaNacimiento().toString() : null);
                callableStatement.setString(7, usuario.getSexo());
                callableStatement.setString(8, usuario.getTelefono());
                callableStatement.setString(9, usuario.getCelular());
                callableStatement.setString(10, usuario.getCurp());
                callableStatement.setInt(11, usuario.getRol().getId());

                if (usuario.Direcciones != null && !usuario.Direcciones.isEmpty()) {
                    callableStatement.setString(12, usuario.Direcciones.get(0).getCalle());
                    callableStatement.setString(13, usuario.Direcciones.get(0).getNumeroInterior());
                    callableStatement.setString(14, usuario.Direcciones.get(0).getNumeroExterior());
                    callableStatement.setInt(15, usuario.Direcciones.get(0).Colonia.getIdColonia());
                } else {
                    callableStatement.setString(12, "");
                    callableStatement.setString(13, "");
                    callableStatement.setString(14, "");
                    callableStatement.setInt(15, 0);
                }

                callableStatement.executeUpdate();
                return true;
            });
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
*/
    @Override
    public Result GetById(int IdUsuario) {
        Result result = new Result();
        try {
            result.Correct = jdbcTemplate.execute("{CALL UsuarioGetById(?,?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
                callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                callableStatement.setInt(2, IdUsuario);
                callableStatement.execute();

                ResultSet resultSet = (ResultSet) callableStatement.getObject(1);

                if (resultSet.next()) {
                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(resultSet.getInt("IdUsuario"));
                    usuario.setNombre(resultSet.getString("Nombre"));
                    usuario.setApellidoPaterno(resultSet.getString("ApellidoPaterno"));
                    usuario.setApellidoMaterno(resultSet.getString("ApellidoMaterno"));
                    usuario.setEmail(resultSet.getString("Email"));
                    usuario.setPassword(resultSet.getString("Password"));
                    usuario.setFechaNacimiento(resultSet.getDate("FechaNacimiento"));
                    usuario.setSexo(resultSet.getString("Sexo"));
                    usuario.setTelefono(resultSet.getString("Telefono"));
                    usuario.setCelular(resultSet.getString("Celular"));
                    usuario.setCurp(resultSet.getString("Curp"));

                    usuario.Rol = new Rol();
                    usuario.Rol.setId(resultSet.getInt("IdRol"));
                    try {
                        usuario.Rol.setRol(resultSet.getString("NombreRol"));
                    } catch (Exception e) {
                    }

                    usuario.Direcciones = new ArrayList<>();

                    int idDireccion = 0;
                    try {
                        idDireccion = resultSet.getInt("IdDireccion");
                    } catch (Exception e) {
                    }

                    if (idDireccion > 0) {
                        Direccion dir = new Direccion();
                        dir.setIdDireccion(idDireccion);
                        dir.setCalle(resultSet.getString("Calle"));
                        dir.setNumeroInterior(resultSet.getString("NumeroInterior"));
                        dir.setNumeroExterior(resultSet.getString("NumeroExterior"));

                        dir.Colonia = new Colonia();
                        dir.Colonia.setIdColonia(resultSet.getInt("IdColonia"));
                        dir.Colonia.setNombre(resultSet.getString("NombreColonia"));

                        dir.Colonia.Municipio = new Municipio();
                        dir.Colonia.Municipio.setIdMunicipio(resultSet.getInt("IdMunicipio"));
                        dir.Colonia.Municipio.setNombre(resultSet.getString("NombreMunicipio"));

                        dir.Colonia.Municipio.Estado = new Estado();
                        dir.Colonia.Municipio.Estado.setIdEstado(resultSet.getInt("IdEstado"));
                        dir.Colonia.Municipio.Estado.setNombre(resultSet.getString("NombreEstado"));

                        dir.Colonia.Municipio.Estado.Pais = new Pais();
                        dir.Colonia.Municipio.Estado.Pais.setIdPais(resultSet.getInt("IdPais"));
                        dir.Colonia.Municipio.Estado.Pais.setNombre(resultSet.getString("NombrePais"));

                        usuario.Direcciones.add(dir);
                    }

                    result.Object = usuario;
                }
                return true;
            });
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result addAll(List<Usuario> usuarios) {
        Result result = new Result();
        System.out.println(usuarios.size());

        try {
            jdbcTemplate.batchUpdate("{CALL ADDUSUARIOS(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}", usuarios, usuarios.size(), (CallableStatement, usuario) -> {
                CallableStatement.setString(1, usuario.getNombre());
                CallableStatement.setString(2, usuario.getApellidoMaterno());
                CallableStatement.setString(3, usuario.getApellidoPaterno());
                CallableStatement.setString(4, usuario.Rol.getRol());
                CallableStatement.setString(5, usuario.getEmail());
                CallableStatement.setString(6, usuario.getPassword());
                CallableStatement.setString(7, usuario.getSexo());
                CallableStatement.setString(8, usuario.getTelefono());
                CallableStatement.setString(9, usuario.getCelular());
                CallableStatement.setString(10, usuario.getCurp());
                java.sql.Date fechaNac = new java.sql.Date(usuario.getFechaNacimiento().getTime());
                CallableStatement.setDate(11, fechaNac);
                CallableStatement.setString(12, usuario.getUsername());
                CallableStatement.setString(13, usuario.Direcciones.get(0).getCalle());
                CallableStatement.setString(14, usuario.Direcciones.get(0).getNumeroExterior());
                CallableStatement.setString(15, usuario.Direcciones.get(0).getNumeroInterior());
                CallableStatement.setString(16, usuario.Direcciones.get(0).getColonia().toString());
            });
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

    @Override

    public Result Update(Usuario usuario) {
        Result result = new Result();
        try {
            jdbcTemplate.update("{call SP_UpdateUsuarioCompleto(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}", ps -> {
                ps.setInt(1, usuario.getIdUsuario());
                ps.setString(2, usuario.getNombre());
                ps.setString(3, usuario.getApellidoPaterno());
                ps.setString(4, usuario.getApellidoMaterno());
                ps.setInt(5, usuario.getRol().getId());
                ps.setString(6, usuario.getEmail());
                ps.setString(7, usuario.getPassword());
                ps.setString(8, usuario.getSexo());
                ps.setString(9, usuario.getTelefono());
                ps.setString(10, usuario.getCelular());
                ps.setString(11, usuario.getCurp());

                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                String fechaStr = (usuario.getFechaNacimiento() != null) ? sdf.format(usuario.getFechaNacimiento()) : null;
                ps.setString(12, fechaStr);

                ps.setString(13, usuario.getUsername());

                if (usuario.getDirecciones() != null && !usuario.getDirecciones().isEmpty()) {
                    ps.setString(14, usuario.getDirecciones().get(0).getCalle());
                    ps.setString(15, usuario.getDirecciones().get(0).getNumeroInterior());
                    ps.setString(16, usuario.getDirecciones().get(0).getNumeroExterior());
                    ps.setInt(17, usuario.getDirecciones().get(0).getColonia().getIdColonia());
                } else {
                    ps.setNull(14, java.sql.Types.VARCHAR);
                    ps.setNull(15, java.sql.Types.VARCHAR);
                    ps.setNull(16, java.sql.Types.VARCHAR);
                    ps.setNull(17, java.sql.Types.NUMERIC);
                }
            });
            result.Correct = true;
        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
        }
        return result;
    }

    @Override
    public Result BuscarUsuario(Usuario usuario) {

        Result result = new Result();

        try {
            result.Correct = jdbcTemplate.execute(
                    "{CALL BusquedaAlumnoDireccionGetAll(?,?,?,?,?)}",
                    (CallableStatementCallback<Boolean>) callableStatement -> {

                        callableStatement.setString(1, usuario.getNombre());
                        callableStatement.setString(2, usuario.getApellidoPaterno());
                        callableStatement.setString(3, usuario.getApellidoMaterno());
                        callableStatement.setInt(4, usuario.Rol.getId());
                        callableStatement.registerOutParameter(5, java.sql.Types.REF_CURSOR);
                        callableStatement.execute();
                        ResultSet resultSet = (ResultSet) callableStatement.getObject(5);
                        result.Objects = new ArrayList<>();

                        while (resultSet.next()) {

                            int IdUsuarioPorIngresar = resultSet.getInt("IdUsuario");

                            if (!result.Objects.isEmpty() && ((Usuario) result.Objects.get(result.Objects.size() - 1)).getIdUsuario() == IdUsuarioPorIngresar) {

                                Direccion direccion = new EVelazquez.ProgramacionNCapasNoviembre25.ML.Direccion();
                                direccion.setCalle(resultSet.getString("Calle"));

                                direccion.setNumeroInterior(resultSet.getString("NumeroInterior"));
                                direccion.Colonia = new Colonia();
                                direccion.Colonia.setIdColonia(resultSet.getInt("IdColonia"));

                                direccion.Colonia.setNombre(resultSet.getString("NombreColonia"));
                                Usuario usuarioBusqueda = ((Usuario) result.Objects.get(result.Objects.size() - 1));
                                usuarioBusqueda.Direcciones.add(direccion);

                            } else {
                                Usuario usuarioBusqueda = new Usuario();
                                usuarioBusqueda.setIdUsuario(IdUsuarioPorIngresar);
                                usuarioBusqueda.setNombre(resultSet.getString("Nombre"));
                                usuarioBusqueda.setApellidoPaterno(resultSet.getString("ApellidoPaterno"));
                                usuarioBusqueda.setApellidoMaterno(resultSet.getString("ApellidoMaterno"));
                                usuarioBusqueda.setCelular(resultSet.getString("Celular"));
                                usuarioBusqueda.setTelefono(resultSet.getString("Telefono"));
                                usuarioBusqueda.setCurp(resultSet.getString("Curp"));
                                usuarioBusqueda.setEmail(resultSet.getString("Email"));
                                usuarioBusqueda.setSexo(resultSet.getString("Sexo"));
                                usuarioBusqueda.setFechaNacimiento(resultSet.getDate("FechaNacimiento"));
                                usuarioBusqueda.setEmail(resultSet.getString("Email"));
                                usuarioBusqueda.setUsername(resultSet.getString("Username"));
                                int IdDireccion = resultSet.getInt("IdDireccion");
                                if (IdDireccion != 0) {
                                    usuarioBusqueda.Direcciones = new ArrayList<>();
                                    Direccion direccion = new Direccion();
                                    direccion.setIdDireccion(IdDireccion);
                                    direccion.setCalle(resultSet.getString("Calle"));

                                    direccion.setNumeroInterior(resultSet.getString("NumeroInterior"));
                                    direccion.Colonia = new Colonia();

                                    direccion.Colonia.setIdColonia(IdDireccion);

                                    direccion.Colonia.setNombre(resultSet.getString("NombreColonia"));
                                    usuarioBusqueda.Direcciones.add(direccion);

                                }
                                result.Objects.add(usuarioBusqueda);
                            }

                        }
                        return true;
                    });

        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }

        return result;
    }
    
    @Mapper(componentModel = "spring")
 
public interface UsuarioMapper {

    List<EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario> toDTOList(List<Usuario> usuarios);
}
}
