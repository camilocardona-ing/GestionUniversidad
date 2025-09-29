/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class GrupoMateria {
    private int codGrupo;
    private String profesor;
    private double promGrupo;
    private int numEstudiantes;
    private int ganaron; 

    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        setCodGrupo(codGrupo);
        setProfesor(profesor);
        setPromGrupo(promGrupo);
        setNumEstudiantes(numEstudiantes);
        setGanaron(ganaron);
    }

    public int getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(int codGrupo) {
        if (codGrupo < 1 || codGrupo > 60) {
            throw new IllegalArgumentException("El codigo del Grupo debe estar entre 1 y 60");
        }
        this.codGrupo = codGrupo;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        if (profesor == null || profesor.trim().isEmpty()) {
            throw new IllegalArgumentException("profesor no puede ser vacio");
        }
        this.profesor = profesor.trim();
    }

    public double getPromGrupo() {
        return promGrupo;
    }

    public void setPromGrupo(double promGrupo) {
        if (promGrupo < 0.0 || promGrupo > 5.0) {
            throw new IllegalArgumentException("El promedio del grupo debe estar entre 0.0 y 5.0");
        }
        this.promGrupo = promGrupo;
    }

    public int getNumEstudiantes() {
        return numEstudiantes;
    }

    public void setNumEstudiantes(int numEstudiantes) {
        if (numEstudiantes < 1 || numEstudiantes > 25) {
            throw new IllegalArgumentException("El numero de estudiantes debe estar entre 1 y 25");
        }
        this.numEstudiantes = numEstudiantes;
        if (ganaron < 0 || ganaron > this.numEstudiantes) {
            throw new IllegalArgumentException("Los que ganaron debe estar entre 0 y numero de estudiantes");
        }
    }

    public int getGanaron() {
        return ganaron;
    }
    public void setGanaron(int ganaron) {
        if (ganaron< 0 || ganaron> numEstudiantes) {
            throw new IllegalArgumentException("Los que ganaron debe estar entre 0 y numero de estudiantes");
        }
        
        this.ganaron = ganaron;
    }
    
    
    public String toString() {
        return "Codigo de grupo=" + codGrupo +
               ", profesor='" + profesor + '\'' +
               ", promGrupo=" + promGrupo +
               ", numEstudiantes=" + numEstudiantes +
               ", ganaron=" + ganaron +
               ", %perdida=" + String.format("%.2f", porcentajePerdida()) + "%}";
    }
    
    
    
    public double porcentajePerdida() {
        if (numEstudiantes == 0) return 0.0; 
        int perdieron= numEstudiantes - ganaron;
        double porcentaje=(perdieron * 100.0) / numEstudiantes;
        return porcentaje;
    }
    
}
