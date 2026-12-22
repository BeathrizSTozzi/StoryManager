import java.util.ArrayList;

public class OrganizaçãoGerencia {
    ArrayList<Organização> orgs = new ArrayList<>();

// ------ MÉTODOS GERAIS
    public Organização buscaOrg(String nome){
        for(Organização a : orgs){
            if(nome.equalsIgnoreCase(a.getNome())){
                return a;
            }
        }
        return null;
    }

    public void addOrganização(Organização o){
        if(buscaOrg(o.getNome()) == null){
            orgs.add(o);
            return;
        }

        System.out.println("\nJá existe uma organização com esse nome.");
    }

    public void removeOrganização(String nome){
        Organização o = buscaOrg(nome);

        if(o != null){
            orgs.remove(o);
            return;
        }

        System.out.println("Organização não encontrada.");
    }

    public void listaOrganizações(){
        if(orgs.isEmpty()){
            System.out.println("Não existem organizações cadastradas.");
            return;
        }

        for(Organização o : orgs){
            o.imprimeOrganização();
        }
    }
}
