public class MS {
      private int[] resposta;
    
    public int[] getResposta()  {
        return resposta;
    }

    public MS(int[] vetor)  {
        this.resposta = vetor;
            mergesort(vetor, 0, vetor.length-1);
    }

        public void mergesort(int[] vetor, int inicio, int fim) {
            //condicao de parada
            if(inicio >= fim) return;

            //quebra
            int meio = (fim + inicio)/2;
            mergesort(vetor, inicio, meio);
            mergesort(vetor, meio + 1, fim);

            //copiar vetores
            int[] esquerda = new int[meio - inicio + 1]; 
            int[] direita = new int[fim - (meio + 1) + 1];

            for(int i = 0; i < esquerda.length; i++) {
                esquerda[i] = vetor[inicio + i]
            }

            for(int i = 0; i < direita.length; i++) {
                direita[i] = vetor[(meio+1) + i]
            }
            
            //comparando os valores nos vetores
            int direitaP = 0;
            int esquerdaP = 0;
            int principalP = inicio;

            while(esquerdaP < esquerda.length && direitaP < direita.length) {
                if(esquerda[esquerdaP] < direita[direitaP]) {
                    vetor[principalP] = esquerda[esquerdaP];
                    principalP++;
                    esquerdaP++;
                } else {
                    vetor[principalP] = direita[direitaP];
                    principalP++;
                    direitaP++;

                }
            }

            while (esquerdaP < esquerda.length) {
                vetor[principalP] = esquerda[esquerdaP];
                principalP++;
                esquerdaP++;

            }

            while (direitaP < direita.length) {
                vetor[principalP] = direita[direitaP];
                principalP++;
                direitaP++;
            }


        }

    

    }


    public static void main (String[] args) {
        int[] teste = {4, 8, 1, 3, 34, 123};

            MS instancia = new QS(teste);

        for (int i : instancia.getResposta()) {
            System.out.println(i);
        }
    }
}