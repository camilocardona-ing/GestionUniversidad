/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class Materia {
   private String codMat;
    private String nomMat; 
    private final int numGrupos;
    private final GrupoMateria[] grupos;  
    private int indice;  

    public Materia(String codMat, String nomMat, int numGrupos) {
        setCodMat(codMat);
        setNomMat(nomMat);
        if (numGrupos < 1 || numGrupos > 12) {
            throw new IllegalArgumentException("Numero de grupos debe estar entre 1 y 12");
        }
        this.numGrupos = numGrupos;
        this.grupos = new GrupoMateria[numGrupos];
        this.indice = 0;
    }
    
    public void agregaGrupo(GrupoMateria grupo) {
        if (indice >= numGrupos){
            throw new IllegalStateException("Vector de grupos lleno (numGrupos=" + numGrupos + ")");
        }
        if (grupo == null) {
            throw new IllegalArgumentException("grupo null");
        }
        grupos[indice++] = grupo;        
    }

    public String getCodMat() {
        return codMat;
    }

    public String getNomMat() {
        return nomMat;
    }

    public int getNumGrupos() {
        return numGrupos;
    }

    public void setCodMat(String codMat) {
        String codMat1 = codMat.trim();
        if (codMat1.length() < 3 || codMat1.length() > 5){
            throw new IllegalArgumentException("Codigo de materia debe tener 3 a 5 caracteres");
        }
        this.codMat = codMat1;
    }

    public void setNomMat(String nomMat) {
        if (nomMat == null || nomMat.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre de la materia, no puede estar vacio");
        }
        this.nomMat = nomMat.trim();
    }
    
    
    @Override
    public String toString() {
        StringBuilder x = new StringBuilder();
        x.append("Codigo de materia='").append(codMat)
         .append("', Nombre de Materia='").append(nomMat)
         .append("', Numero de grupos=").append(numGrupos)
         .append(", indice=").append(indice).append("}\n");
        for (int i =0; i< indice; i++) {
            x.append("  [").append(i).append("] ").append(grupos[i]).append("\n");
        }
        return x.toString();
    }
    
    public String buscaGrupo(int codGrupo) {
        for (int i=0; i< indice; i++) {
            if (grupos[i].getCodGrupo() == codGrupo) {
                return grupos[i].toString();
            }
        }
        return "No existe un grupo con este codigo.";
    }
    
    
    
    public double mayorPromedioDeGrupo() {
        if (indice == 0){
            return -1.0;
        }
        double mayor = grupos[0].getPromGrupo();
        for (int i = 1; i < indice; i++) {
            if (grupos[i].getPromGrupo() > mayor) mayor = grupos[i].getPromGrupo();
        }
        return mayor;
    }
    public void modificarProfesor(int codGrupo, String otroProfesor) {
        for (int i =0; i< indice; i++) {
            if (grupos[i].getCodGrupo() == codGrupo) {
                grupos[i].setProfesor(otroProfesor);
                return;
            }
        }
    }
}
    

