/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package EVelazquez.ProgramacionNCapasNoviembre25.DAO;
import EVelazquez.ProgramacionNCapasNoviembre25.JPA.Usuario;
import EVelazquez.ProgramacionNCapasNoviembre25.ML.Result;
public interface IUsuarioJPA {
    Result GetAll();
    Result Add(Usuario usuario);
    Result Update(Usuario usuario);
    Result GetById(int idUsuario);
    Result Delete(int idUsuario);
}
