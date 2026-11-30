import java.util.Random;

public class Funcionalidades {

    Random random = new Random();

    final int FACIL = 6;
    final int DIFICIL = 8;

    static final String[] NOMES = {"agua", "submarino", "destroier", "cruzador", "encouracado", "portaAvioes"};
    static final int PONTOS_ACERTO = 10;

    int tamanho;
    int tiros;
    int[] frota;

    boolean[][] navios;
    boolean[][] atirado;
    int[][] tamanhoNavio;


    int totPartes;
    int tirosUsados;
    int acertos;

    int pontos;
    boolean venceu = false;
    boolean perdeu = false;


    /*Definindo a dificuldade*/
    public Funcionalidades(boolean dificil) {
        if (dificil) {
            tamanho = DIFICIL;
            tiros = 40;
            frota = new int[]{0, 6, 2, 2, 2, 1}; /*Define a qtd de cada navio*/
        } else {
            tamanho = FACIL;
            tiros = 30;
            frota = new int[]{0, 4, 2, 1, 1, 1};
        }

        /*Cálculo das qtds de navios e suas partes*/
        for (int i = 1; i < frota.length; i++) {
            totPartes += frota[i] * i;
        }

        navios = new boolean[tamanho][tamanho];
        atirado = new boolean[tamanho][tamanho];
        tamanhoNavio = new int[tamanho][tamanho];

    }

    /*Define a posição dos navios*/
    public boolean posicionarNavios(){
        for(int i = frota.length - 1; i >= 1; i--){
            for(int j = 0; j < frota[i]; j++){
                if(!posicionarNavio(i)){
                    return false;
                }
            }
        }
        return true;
    }

    private boolean posicionarNavio(int comprimento) {
        int tentativas = 0;
        while (tentativas < 3000) {
            int linha = random.nextInt(tamanho);
            int coluna = random.nextInt(tamanho);
            boolean horizontal = random.nextBoolean();
            tentativas++;

            /*Condição para verificar se o navio cabe na matriz*/
            if (horizontal && coluna + comprimento > tamanho) {
                continue;
            }
            if (!horizontal && linha + comprimento > tamanho) {
                continue;
            }

            boolean livre = true;
            for (int parte = 0; parte < comprimento; parte++) {
                int l = linha + (horizontal ? 0 : parte);
                int c = coluna + (horizontal ? parte : 0);

                if (navios[l][c]) {
                    livre = false;
                    break;
                }
            }
            /*Posicionar o navio*/
            if (livre) {
                for (int parte = 0; parte < comprimento; parte++) {
                    int l = linha + (horizontal ? 0 : parte);
                    int c = coluna + (horizontal ? parte : 0);
                    navios[l][c] = true;
                    tamanhoNavio[l][c] = comprimento;

                }
                return true;
            }
        }
        return false;
    }


    public boolean iniciarMatriz(){
        return posicionarNavios();
    }
    /*Tiros*/
    public ResultadoTiro atirar(int linha,int coluna) {
        if(venceu || perdeu){
            return ResultadoTiro.INVALIDO;
        }
        if (linha < 0 || linha >= tamanho || coluna < 0 || coluna >= tamanho) {
            return ResultadoTiro.INVALIDO;
        }
        if (atirado[linha][coluna]) {
            return ResultadoTiro.INVALIDO;
        }
        atirado[linha][coluna] = true;
        tirosUsados++;

        if (navios[linha][coluna]) {
            acertos++;
            pontos += PONTOS_ACERTO;
            fimDoJogo();
           return ResultadoTiro.ACERTO;
        }
        fimDoJogo();
        return ResultadoTiro.AGUA;
    }

    private void fimDoJogo(){
        if(acertos == totPartes){
            venceu = true;
        }else if(tirosUsados >= tiros){
            perdeu = true;
        }
    }

    public int obterTamanhoNavio(int linha, int coluna) {
        return tamanhoNavio[linha][coluna];
    }
    public int obterTotalPartes() { return totPartes; }
    public boolean vitoria(){
        return venceu;
    }
    public boolean derrota(){
        return perdeu;
    }

    // Informações do painel
    public int obterTirosRestantes() {
        return tiros - tirosUsados;
    }
    public int obterPontuacao() {
        return pontos;
    }
    public int obterAcertos() {
        return acertos;
    }

}