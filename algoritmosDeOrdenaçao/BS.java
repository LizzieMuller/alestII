public class BS {
    private int[] = resposta;
    
    public int[] getResposta()  {
        return resposta;
        
    }

    public BS(int[] vetor)  {
        this.resposta = vetor;
        bubblesort(vetor);
    }

        public void bubblesort(int[] vetor) {
        
        //externo
         for(int j = 0; j < vetor.length; j++)  {
            //interno
            boolean trocou = false;
            for(int i = 0; i < vetor.length - j - 1; i++) {
           
                    if(vetor[i] > vetor[i+1]) {
                    //troca
                    trocou = true;
                    int temp = vetor[i];
                    vetor[i] = vetor[i-1];
                    vetor[i+1] = temp;

                }
            }

            if(!trocou){
                return;
            }

        }

    }

    public static void main (String[] args) {
        int[] teste = {4, 8, 1, 3, 34, 123}
    }

}