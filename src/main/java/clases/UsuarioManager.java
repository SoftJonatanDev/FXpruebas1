
package clases;

import java.util.ArrayList;


public class UsuarioManager {
    
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public static void registrar(String nombreUsuario, String contrasena){
        usuarios.add(new Usuario(nombreUsuario,contrasena));
    }
    
    public static boolean validarLogin(String nombreUsuario,String contrasena){
        for(Usuario u : usuarios){
            if(u.getNombreUsuario().equals(nombreUsuario) &&
               u.getContrasena().equals(contrasena)){
                return true;
            }
        }
        return false;
    }
    
}
