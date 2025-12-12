/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EVelazquez.ProgramacionNCapasNoviembre25.DAO;


import org.springframework.transaction.annotation.Transactional;
import EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Result;
import EVelazquez.ProgramacionNCapasNoviembre25.Configuration.ModelMapperConfig;
import EVelazquez.ProgramacionNCapasNoviembre25.JPA.Direccion;
import java.util.ArrayList;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioJPADAOImplementation implements IUsuarioJPA{
    
    @Autowired
    private EntityManager entityManager;
    
    //@Autowired
    //private ModelMapper modelMapper;
    
    @Override
public Result GetAll() {
    
    TypedQuery<Usuario> queryUsuario = entityManager.createQuery(
        "SELECT DISTINCT u FROM Usuario u LEFT JOIN FETCH u.Direcciones", 
        Usuario.class
    );
    
    List<Usuario> usuarios = queryUsuario.getResultList();
    Result result = new Result();
    
    ModelMapper modelMapper = new ModelMapper();
    
    result.Objects = new ArrayList<>();
    
    for (Usuario usuario : usuarios) {
        EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario usuarioML = 
            modelMapper.map(usuario, EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario.class);
        
        result.Objects.add(usuarioML);
    }
    
    return result;
}
    
    
    @Transactional
    @Override
    public Result Add(Usuario usuario){
        Result result = new Result();
        
        try{
            entityManager.persist(usuario);
            //guardar la direccion
            usuario.Direcciones.get(0).Usuario = new Usuario();
            usuario.Direcciones.get(0).Usuario.setIdUsuario(usuario.getIdUsuario());
            
            entityManager.persist(usuario.Direcciones.get(0));
            
        }catch(Exception ex){
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    
 @Transactional
    @Override
    public Result Update(Usuario usuario) {
        Result result = new Result();
        try {
            EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario usuarioExistente = 
                entityManager.find(EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario.class, usuario.getIdUsuario());

            if (usuarioExistente == null) {
                result.Correct = false;
                result.ErrorMessage = "Error: El usuario no existe";
                return result;
            }

            usuarioExistente.setNombre(usuario.getNombre());
            usuarioExistente.setApellidoPaterno(usuario.getApellidoPaterno());
            usuarioExistente.setApellidoMaterno(usuario.getApellidoMaterno());
            usuarioExistente.setEmail(usuario.getEmail());
            usuarioExistente.setPassword(usuario.getPassword());
            usuarioExistente.setSexo(usuario.getSexo());
            usuarioExistente.setTelefono(usuario.getTelefono());
            usuarioExistente.setCelular(usuario.getCelular());
            usuarioExistente.setCurp(usuario.getCurp());
            usuarioExistente.setFechaNacimiento(usuario.getFechaNacimiento());
            usuarioExistente.setUsername(usuario.getUsername());
            usuarioExistente.setStatus(usuario.isStatus());

            if (usuario.getRol() != null) {
                EVelazquez.ProgramacionNCapasNoviembre25.JPA.Rol rolReal = 
                    entityManager.find(EVelazquez.ProgramacionNCapasNoviembre25.JPA.Rol.class, usuario.getRol().getIdRol());
                usuarioExistente.setRol(rolReal);
            }

            if (usuario.getDirecciones() != null && !usuario.getDirecciones().isEmpty()) {
                EVelazquez.ProgramacionNCapasNoviembre25.JPA.Direccion direccionInput = usuario.getDirecciones().get(0);
                EVelazquez.ProgramacionNCapasNoviembre25.JPA.Direccion direccionExistente;
                
                if (usuarioExistente.getDirecciones().isEmpty()) {
                    direccionExistente = new EVelazquez.ProgramacionNCapasNoviembre25.JPA.Direccion();
                    direccionExistente.setUsuario(usuarioExistente);
                    usuarioExistente.getDirecciones().add(direccionExistente);
                } else {
                    direccionExistente = usuarioExistente.getDirecciones().get(0);
                }

                direccionExistente.setCalle(direccionInput.getCalle());
                direccionExistente.setNumeroExterior(direccionInput.getNumeroExterior());
                direccionExistente.setNumeroInterior(direccionInput.getNumeroInterior());

                if (direccionInput.getColonia() != null && direccionInput.getColonia().getIdColonia() > 0) {
                    EVelazquez.ProgramacionNCapasNoviembre25.JPA.Colonia coloniaReal = 
                        entityManager.find(EVelazquez.ProgramacionNCapasNoviembre25.JPA.Colonia.class, direccionInput.getColonia().getIdColonia());
                    direccionExistente.setColonia(coloniaReal);
                }
            }
            
            result.Correct = true;

        } catch (Exception ex) {
            result.Correct = false;
            result.ErrorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

@Override
public Result GetById(int idUsuario) {
    Result result = new Result();
    try {
        EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario usuarioJPA = 
                entityManager.find(EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario.class, idUsuario);

        if (usuarioJPA != null) {
            
            try {
                if(usuarioJPA.getRol() != null) {
                    usuarioJPA.getRol().getNombre();
                }
                if(usuarioJPA.getDirecciones() != null) {
                    usuarioJPA.getDirecciones().size();
                    
                    for(var dir : usuarioJPA.getDirecciones()){
                        if(dir.getColonia() != null){
                            dir.getColonia().getNombre();
                            if(dir.getColonia().getMunicipio() != null){
                                dir.getColonia().getMunicipio().getNombre();
                                if(dir.getColonia().getMunicipio().getEstado() != null){
                                    dir.getColonia().getMunicipio().getEstado().getNombre();
                                    if(dir.getColonia().getMunicipio().getEstado().getPais() != null){
                                        dir.getColonia().getMunicipio().getEstado().getPais().getNombre();
                                    }
                                }
                            }
                        }
                    }
                }
            } catch(Exception exLazy) {
                System.out.println(exLazy.getMessage());
            }

            ModelMapper modelMapper = new ModelMapper();
            EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario usuarioML = 
                    modelMapper.map(usuarioJPA, EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario.class);
            
            if (usuarioJPA.getRol() != null) {
                if (usuarioML.Rol == null) usuarioML.Rol = new EVelazquez.ProgramacionNCapasNoviembre25.ML.Rol();
                usuarioML.Rol.setId(usuarioJPA.getRol().getIdRol());
            }

            if (!usuarioJPA.getDirecciones().isEmpty() && usuarioML.Direcciones != null && !usuarioML.Direcciones.isEmpty()) {
                 try {
                     var dirJPA = usuarioJPA.getDirecciones().get(0);
                     var dirML = usuarioML.Direcciones.get(0);
                     
                     if (dirJPA.getColonia() != null) {
                         dirML.Colonia.setIdColonia(dirJPA.getColonia().getIdColonia());
                         
                         if (dirJPA.getColonia().getMunicipio() != null) {
                             dirML.Colonia.Municipio.setIdMunicipio(dirJPA.getColonia().getMunicipio().getIdMunicipio());
                             
                             if (dirJPA.getColonia().getMunicipio().getEstado() != null) {
                                 dirML.Colonia.Municipio.Estado.setIdEstado(dirJPA.getColonia().getMunicipio().getEstado().getIdEstado());
                                 
                                 if (dirJPA.getColonia().getMunicipio().getEstado().getPais() != null) {
                                     dirML.Colonia.Municipio.Estado.Pais.setIdPais(dirJPA.getColonia().getMunicipio().getEstado().getPais().getIdPais());
                                 }
                             }
                         }
                     }
                 } catch (Exception e) { }
            }

            result.Object = usuarioML;
            result.Correct = true;
        } else {
            result.Correct = false;
        }
    } catch (Exception ex) {
        result.Correct = false;
        result.ErrorMessage = ex.getMessage();
        result.ex = ex;
    }
    return result;
}
@Transactional
@Override
public Result Delete(int idUsuario) {
    Result result = new Result();
    try {
        EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario usuario = 
            entityManager.find(EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario.class, idUsuario);

        if (usuario != null) {
            entityManager.remove(usuario);
            result.Correct = true;
            result.ErrorMessage = "Usuario eliminado correctamente";
        } else {
            result.Correct = false;
            result.ErrorMessage = "No se pudo encontrar el usuario con ID: " + idUsuario;
        }
    } catch (Exception ex) {
        result.Correct = false;
        result.ErrorMessage = "Error al eliminar: " + ex.getLocalizedMessage();
        result.ex = ex;
    }
    return result;
}


}

