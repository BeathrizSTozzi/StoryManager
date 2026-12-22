import java.util.ArrayList;

public class Organização{
    private String nome;
    private String desc;
    private Personagem fundador;
    private ArrayList<Afiliado> membros = new ArrayList<>();

    // CRIA OBJETO POR NOME
    public Organização(String n){
        this.nome = n;
    }

// ------ MÉTODOS SET
    public void setNome(String n){
        this.nome = n;
    }

    public void setDesc(String d){
        this.desc = d;
    }

    public void setFundador(Personagem f){
        this.fundador = f;
    }

// ------ MÉTODOS GET
    public String getNome(){
        return this.nome;
    }

    public String getDesc(){
        return this.desc;
    }

    public Personagem getFundador(){
       return this.fundador;
    }

// ------ MÉTODOS IMPRIME
    public void imprimeOrganizaçãoInteira(){
        System.out.println("\nOrganização - " + nome + " | Fundador: " + fundador.getNome());
        System.out.println("' " + desc + " '");
    }

    public void imprimeOrganização(){
        System.out.println("\nOrganização - " + nome);
        System.out.println("' " + desc + " '");
    }

// ------ MÉTODOS MEMBROS
    public void addMembro(Afiliado m){
        membros.add(m);
    }

    public void removeMembro(Afiliado m){
        membros.remove(m);
    }

    public void listaMembros(){
        if(membros.isEmpty()){
            System.out.println("Essa organização não possui membros.");
            return;
        }

        for(Afiliado m : membros){
            System.out.println(m);
        }
    }
}

