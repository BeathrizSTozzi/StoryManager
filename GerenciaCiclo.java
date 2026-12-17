import java.util.ArrayList;

public class GerenciaCiclo {
    private ArrayList<Ciclo> ciclos = new ArrayList<>();

// ------ MÉTODOS CICLO
    public void addCiclo(int num, int ah){
        if(buscaCiclo(num) == null){
            ciclos.add(new Ciclo(num, ah));
            return;
        }
        System.out.println("\nEsse ciclo já existe.");
    }

    public Ciclo buscaCiclo(int num){
        for(Ciclo c : ciclos){
            if(num == c.getNum()){
                return c; // retorna objeto caso exista
            }
        }
        return null; // retorna null caso não exista
    }

// ------ MÉTODOS LISTA
    public void listaCiclo(){
        if(ciclos.isEmpty()){
            System.out.println("A lista está vazia.");
            return;
        } // validação caso lista vazia.

        for(Ciclo c : ciclos){
            c.imprimeCiclo();
        }
    }

    public void listaCicloEra(String era){
        if(ciclos.isEmpty()){
            System.out.println("A lista está vazia.");
            return;
        } // validação caso lista vazia.

        for(Ciclo c : ciclos){
            if (c.getEra().equals(era)){
                c.imprimeCiclo();
            }
        }
    }

    public void listaCicloAto(String ato){
        if(ciclos.isEmpty()){
            System.out.println("A lista está vazia.");
            return;
        } // validação caso lista vazia.

        for(Ciclo c : ciclos){
            if (c.getAto().equals(ato)){
                c.imprimeCiclo();
            }
        }
    }

    public void listaCicloIntervalo(int co, int f){
        if(ciclos.isEmpty()){
            System.out.println("A lista está vazia.");
            return;
        } // validação caso lista vazia.

        for(Ciclo c : ciclos){
            if(c.getNum() >= co && c.getNum() <= f){
                c.imprimeCiclo();
            }
        }
    }
}
