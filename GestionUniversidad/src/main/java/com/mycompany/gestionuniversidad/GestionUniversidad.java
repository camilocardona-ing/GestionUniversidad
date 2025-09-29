/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionuniversidad;
import modelo.GrupoMateria;
import modelo.Materia;
import java.util.Scanner;

/**
 *
 * @author camilocardonasuarez
 */
public class GestionUniversidad {
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Materia materia =crearMateria();

        System.out.print("¿Cuántos grupos vas a ingresar? (menor o igual a " + materia.getNumGrupos() + "): ");
        int n=Integer.parseInt(teclado.nextLine());
        for (int i =0; i< n; i++) {
            System.out.println("\nGrupo #" + (i+1) + "");
            GrupoMateria g=crearGrupo();
            materia.agregaGrupo(g);
        }

        
        System.out.println("\n ESTADO MATERIA");
        System.out.println(materia);

        System.out.print("\nCodigo de grupo a buscar: ");
        int cod= Integer.parseInt(teclado.nextLine());
        System.out.println(materia.buscaGrupo(cod));

        System.out.printf("Mayor promedio de grupo: %.2f%n", materia.mayorPromedioDeGrupo());

        System.out.print("\nCodigo de grupo para cambiar profesor: ");
        int c =Integer.parseInt(teclado.nextLine());
        System.out.print("Nuevo profesor: ");
        String p =teclado.nextLine();
        materia.modificarProfesor(c, p);

        System.out.println("\nESTADO FINAL");
        System.out.println(materia);
    }

    
    public static GrupoMateria crearGrupo() {
        System.out.print("Codigo del Grupo de 1 hasta 60: ");
        int codGrupo =Integer.parseInt(teclado.nextLine());
        System.out.print("profesor: ");
        String profesor=teclado.nextLine();
        System.out.print("Promedio del grupo 0 a 5: ");
        double promGrupo= Double.parseDouble(teclado.nextLine()); 
        System.out.print("Numero de estudiantes 1 a 25: ");
        int numEst= Integer.parseInt(teclado.nextLine());
        System.out.print("Ganaron de 0 a " + numEst + ": ");
        int ganaron= Integer.parseInt(teclado.nextLine());
        return new GrupoMateria(codGrupo, profesor, promGrupo, numEst, ganaron);
    }

    
    
    public static Materia crearMateria() {
        System.out.print("Codigo de Materia 3 a 5 caracteres: ");
        String codMat= teclado.nextLine();
        System.out.print("Nombre de Materia: ");
        String nomMat= teclado.nextLine();
        System.out.print("Numero de grupos de 1 a 12: ");
        int numGrupos= Integer.parseInt(teclado.nextLine());
        return new Materia(codMat, nomMat, numGrupos);
    }

}
