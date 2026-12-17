public class Ciclo {
    private int num;
    private String era;
    private String ato;
    private int anosHistoria;

    public Ciclo(int num, int anosHistoria){
        this.num = num;
        this.anosHistoria = anosHistoria;

        // COLOCA ERA
        colocaEra(0, 2, "Era Calamitosa");
        colocaEra(4, 19, "Era da Guerra Consciente I");
        colocaEra(20, 33, "Era do Natural");
        colocaEra(34, 89, "Era da Praga");
        colocaEra(90, 140, "Era da Mudança");
        colocaEra(142, 189, "Era da Luz");
        colocaEra(190, 257, "Era do Declínio");

        // COLOCA ATO
        colocaAto(1, 3, "Ato da Conquista");
        colocaAto(3, 16, "Ato do Monopólio");
        colocaAto(16, 19, "Ato da Revolução");
        colocaAto(20, 826, "Ato da Evolução");
        colocaAto(27, 873, "Ato da Regressão");
        colocaAto(34, 894, "Ato Mórbido");
        colocaAto(36, 59, "Ato da Guerra Mundana I");
        colocaAto(55, 59, "Ato da Guerra dos Avatares");
        colocaAto(90, 95, "Ato da Guerra Mundana II");
    }

// ------ MÉTODOS SET
    public void setNum(int num){
        this.num = num;
    }

    public void setEra(String era){
        this.era = era;
    }

    public void setAto(String ato){
        this.ato = ato;
    }

    public void setAnosHistoria(int d){
        this.anosHistoria = d;
    }

// ------ MÉTODOS GET
    public int getNum(){
        return num;
    }

    public String getEra(){
        return era;
    }

    public String getAto(){
        return ato;
    }

    public int getAnosHistoria(){
        return anosHistoria;
    }

// ------ MÉTODOS IMPRIME
    public void imprimeCiclo(){
        System.out.println("\nCiclo " + num + " | Era " + era + " | Ato " + ato + "\nDuração: " + anosHistoria + "AH");
    }


// ------ OUTROS MÉTODOS 
    public void colocaEra(int beg, int end, String era){
        if(this.num >= beg && this.num <= end){
            this.era = era;
        }
        else{
            this.era = "Desconhecido";
        }
    }

    public void colocaAto(int beg, int end, String ato){
        if(this.num >= beg && this.num <= end){
            this.ato = ato;
        }
        else{
            this.ato = "Desconhecido";
        }
    }
}
