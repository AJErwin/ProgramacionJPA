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
    public Result GetAll(){
        //JPQL - para consulta de datos
        TypedQuery<Usuario> queryUsuario = entityManager.createQuery("FROM Usuario", Usuario.class);
        List<Usuario> usuarios = queryUsuario.getResultList();
        Result result = new Result();
        
        ModelMapper modelMapper = new ModelMapper();
        
        result.Objects = new ArrayList<>();
        for (Usuario usuario : usuarios){
            
            EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario usuarioML = modelMapper.map(usuario, EVelazquez.ProgramacionNCapasNoviembre25.ML.Usuario.class);
            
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
            
    
    
}


