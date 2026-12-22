public class Mundo {
    private String nome;
    private Personagem criador;
    private String estado;
    private String desc;

    // CRIA OBJETO INTEIRO
    public Mundo(String nome, Personagem criador, String estado){
        this.nome = nome;
        this.criador = criador;
        this.estado = estado;
    }

    // CRIA OBJETO POR NOME
    public Mundo(String nome){
        this.nome = nome;
    }

// ------ MÉTODOS SET
    public void setNome(String n){
        this.nome = n;
    }

    public void setCriador(Personagem p){
        this.criador = p;
    }

    public void setEstado(String e){
        this.estado = e;
    }

    public void setDesc(String desc){
        this.desc = desc;
    }

// ------ MÉTODOS GET
    public String getNome(){
        return nome;
    }

    public Personagem getCriador(){
        return criador;
    }

    public String getEstado(){
        return estado;
    }

    public String getDesc(){
        return desc;
    }

// ------ MÉTODOS IMPRIME
    public void imprimeMundo(){
        if(criador != null && !criador.getNome().isBlank()){
            System.out.println("Nome: " + nome + "| Estado: " + estado);
            System.out.println("\nCriador: " + criador.getNome());
            
            if(desc != null && !desc.isBlank()){
                System.out.println("\n' " + desc + " '"); 
            }//imprime descrição somente caso haja uma
        }

        else{
            System.out.println("Nome: " + nome + "| Estado: " + estado);
            if(desc != null && !desc.isBlank()){
                System.out.println("\n' " + desc + " '"); 
            }//imprime descrição somente caso haja uma
        }//imprime mundo quando não há criador
    }
}
