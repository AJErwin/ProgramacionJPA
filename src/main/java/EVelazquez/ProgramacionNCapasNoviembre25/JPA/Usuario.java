/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EVelazquez.ProgramacionNCapasNoviembre25.JPA;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "USUARIO")

public class Usuario {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="idusuario")
private int IdUsuario;

@Column(name = "nombre")
private String Nombre;

@Column (name = "apellidopaterno")
private String ApellidoPaterno;

@Column (name = "apellidomaterno")
private String ApellidoMaterno;

@Column (name = "email")
private String Email;

@Column (name = "password")
private String password;

@Column (name = "sexo")
private String Sexo;

@Column (name = "telefono")
private String Telefono;

@Column (name = "celular")
private String Celular;

@Column (name = "curp")
private String Curp;

@Column (name = " fechanacimiento")
private Date FechaNacimiento;

@Column (name  = "username")
private String Username;

@ManyToOne
@JoinColumn(name = "rol")
public Rol Rol;

@OneToMany(mappedBy ="Usuario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
public List<Direccion> Direcciones = new ArrayList<>();

@Column(name = "status")
private boolean Status;

public boolean isStatus() {
    return Status;
}

public void setStatus(boolean Status) {
    this.Status = Status;
}
    public int getIdUsuario() {
        return IdUsuario;
    }

    public void setIdUsuario(int IdUsuario) {
        this.IdUsuario = IdUsuario;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellidoPaterno() {
        return ApellidoPaterno;
    }

    public void setApellidoPaterno(String ApellidoPaterno) {
        this.ApellidoPaterno = ApellidoPaterno;
    }

    public String getApellidoMaterno() {
        return ApellidoMaterno;
    }

    public void setApellidoMaterno(String ApellidoMaterno) {
        this.ApellidoMaterno = ApellidoMaterno;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setSexo(String Sexo) {
        this.Sexo = Sexo;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getCelular() {
        return Celular;
    }

    public void setCelular(String Celular) {
        this.Celular = Celular;
    }

    public String getCurp() {
        return Curp;
    }

    public void setCurp(String Curp) {
        this.Curp = Curp;
    }

    public Date getFechaNacimiento() {
        return FechaNacimiento;
    }

    public void setFechaNacimiento(Date FechaNacimiento) {
        this.FechaNacimiento = FechaNacimiento;
    }

    

    public String getUsername() {
        return Username;
    }

    public void setUsername(String Ussername) {
        this.Username = Ussername;
    }

    public Rol getRol() {
        return Rol;
    }

    public void setRol(Rol Rol) {
        this.Rol = Rol;
    }

    public List<Direccion> getDirecciones() {
        return Direcciones;
    }

    public void setDirecciones(List<Direccion> Direcciones) {
        this.Direcciones = Direcciones;
    }

    

    



}
