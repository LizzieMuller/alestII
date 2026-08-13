public class QS {
      private int[] = resposta;
    
    public int[] getResposta()  {
        return resposta;
    }

    public QS(int[] vetor)  {
        this.resposta = vetor;
        quicksort(vetor, 0, vetor.length-1);
    }

        public void quicksort(int[] vetor, int inicio, int fim) {
            if(inicio >= fim)

            int pivo = vetor[fim];
            int separador = inicio;

            for(int i = inicio; i < fim; i++){
                if(vetor[i] < pivo){
                    int temp = vetor[i];
                    vetor[i] = vetor[separador];
                    vetor[separador] = temp;
                    separador++;
                }
            }

            int temp = vetor[separador];
            vetor[separador] = pivo;
            vetor[fim] = temp;
        

        }


    public static void main (String[] args) {
        int[] teste = {4, 8, 1, 3, 34, 123};

        QS instancia = new QS(teste);

        for (int i : instancia.getResposta()) {
            System.out.println(i);
        }
    }
}