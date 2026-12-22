public class Afiliado{
    private Organização org;
    private Personagem mem;
    private Ciclo ciclo;

    // CRIA OBJETO INTEIRO
    public Afiliado(Organização n, Personagem p, Ciclo c){
        this.org = n;
        this.mem = p;
        this.ciclo = c;
    }

// ------ GETTERS
    public Organização getOrg(){
        return this.org;
    }

    public Personagem getMem(){
        return this.mem;
    }

    public Ciclo getCiclo(){
        return this.ciclo;
    }

// ------ SETTERS
    public void setOrg(Organização org){
        this.org = org;
    }

    public void setMem(Personagem mem){
        this.mem = mem;
    }

    public void setCiclo(Ciclo ciclo){
        this.ciclo = ciclo;
    }

//  ------ MÉTODOS IMPRIME
    @Override
    public String toString(){
        return "Organização: " + org.getNome() +
           "\nPersonagem: " + mem.getNome() +
           "\nCiclo: " + ciclo.getNum();
    }
}