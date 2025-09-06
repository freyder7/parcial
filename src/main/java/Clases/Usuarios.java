/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author Estudiantes
 */
public class Usuarios {
    private String Nombre;
    private String Apellidos;
    private String Email;
    private String Nickname;
    private String Clave;
    
    
    private static List<Usuarios> ListaUsuarios = new ArrayList<>();
    
    public Usuarios(String nombre, String apellidos, String email, String nickname, String clave) {
        this.Nombre = nombre;
        this.Apellidos = apellidos;
        this.Email = email;
        this.Nickname = nickname;
        this.Clave = clave;
    }
    /**
     * @return the Nombre
     */
    public String getNombre() {
        return Nombre;
    }

    /**
     * @param Nombre the Nombre to set
     */
    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    /**
     * @return the Apellidos
     */
    public String getApellidos() {
        return Apellidos;
    }

    /**
     * @param Apellidos the Apellidos to set
     */
    public void setApellidos(String Apellidos) {
        this.Apellidos = Apellidos;
    }

    /**
     * @return the Email
     */
    public String getEmail() {
        return Email;
    }

    /**
     * @param Email the Email to set
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * @return the Nickname
     */
    public String getNickname() {
        return Nickname;
    }

    /**
     * @param Nickname the Nickname to set
     */
    public void setNickname(String Nickname) {
        this.Nickname = Nickname;
    }

    /**
     * @return the Clave
     */
    public String getClave() {
        return Clave;
    }

    /**
     * @param Clave the Clave to set
     */
    public void setClave(String Clave) {
        this.Clave = Clave;
    }
    
    public static void guardarUsuario(String nombre, String apellidos, String email, String nickname, String clave){
        Usuarios nuevo = new Usuarios(nombre, apellidos, email, nickname, clave);
        ListaUsuarios.add(nuevo);
        
        System.out.println("Usuario registrado exitosamente.");
    }
    public static Usuarios validarUsuario(String nickname, String clave) {
        for (Usuarios u : ListaUsuarios) {
            if (u.getNickname().equals(nickname) && u.getClave().equals(clave)) {
                return u;
            }
        }
        return null;
    }
    
   
   
    
    
}
