public class Personagem {
    private String nome;
    private int idade;
    private Ciclo ciclo;
    private Mundo mundo;
    private String genero;
    private String estado;
    private String caminho;
    private String inclinacao;
    private String afinidade;
    private String desc;

    // CRIA OBJETO INTEIRO
    public Personagem(String nome, int idade, Ciclo n, Mundo mundo, String genero, String estado, String cam, String incli, String af){
        this.nome = nome;
        this.idade = idade;
        this.ciclo = n;
        this.mundo = mundo;
        this.genero = genero;
        this.estado = estado;
        this.caminho = cam;
        this.inclinacao = incli;
        this.afinidade = af;
    }

    // CRIA OBJETO POR NOME
    public Personagem(String nome){
        this.nome = nome;
    }

// ------ MÉTODOS SET
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setIdade(int i){
        this.idade = i;
    }

    public void setCiclo(Ciclo ciclo){
        this.ciclo = ciclo;
    }

    public void setMundo(Mundo mundo){
        this.mundo = mundo;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setCaminho(String caminho){
        this.caminho = caminho;
    }

    public void setInclinacao(String inclinacao){
        this.inclinacao = inclinacao;
    }

    public void setAfinidade(String afinidade){
        this.afinidade = afinidade;
    }

    public void setDesc(String d){
        this.desc = d;
    }


// ------ MÉTODOS GET
    public String getNome(){
        return nome;
    }

    public int getIdade(){
        return idade;
    }

    public Ciclo getCiclo(){
        return ciclo;
    }

    public Mundo getMundo(){
        return mundo;
    }

    public String getGenero(){
        return genero;
    }

    public String getEstado(){
        return estado;
    }

    public String getCaminho(){
        return caminho;
    }

    public String getInclinacao(){
        return inclinacao;
    }

    public String getAfinidade(){
        return afinidade;
    }

    public String getDesc(){
        return desc;
    }

// ------ MÉTODOS IMPRIME
    public void imprimePersonagemFicha(){
        System.out.println("Nome: " + nome + "\nIdade: " + idade + "\nGênero: " + genero);
        System.out.println("\nMundo:" + mundo.getNome() + "\nCiclo: " + ciclo.getNum() + "\nEstado:" + estado);
        System.out.println("\nCaminho: " + caminho + " | Inclinação: " + inclinacao + " | Afinidade: " + afinidade);
    }

    public void imprimePersonagemPrincipal(){
        System.out.println("Nome: " + nome + "\nCiclo: " + ciclo.getNum() + "\nEstado: " + estado);
        if(desc != null){
            System.out.println("' " + desc + " '");
        }
    }

// ------ OUTROS MÉTODOS 
    
}
