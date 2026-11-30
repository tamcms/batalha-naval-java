import java.util.Random;

public class Funcionalidades {

    Random random = new Random();

    final int FACIL = 6;
    final int DIFICIL = 8;

    static final String[] NOMES = {"agua", "submarino", "destroier", "cruzador", "encouracado", "portaAvioes"};
    static final int PONTOS_ACERTO = 10;
    static final int BONUS_AFUNDAR = 30;

    int tamanho;
    int tiros;
    int[] frota;

    boolean[][] navios;
    boolean[][] atirado;
    int[][] tamanhoNavio;
    int[][] idNavio;
    int[] acertosNavio;
    int proximoId = 1;

    int totNavios;
    int totPartes;
    int tirosUsados;
    int acertos;
    int afundados;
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
            totNavios += frota[i];
            totPartes += frota[i] * i;
        }

        navios = new boolean[tamanho][tamanho];
        atirado = new boolean[tamanho][tamanho];
        tamanhoNavio = new int[tamanho][tamanho];
        idNavio = new int[tamanho][tamanho];
        acertosNavio = new int[totNavios + 1];
    }

    /*Define a posição dos navios*/
    public boolean posicionarNavios() {
        for (int i = 1; i < frota.length; i++) {
            for (int j = 0; j < frota[i]; j++) {
                if (!posicionarNavio(i)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean posicionarNavio(int comprimento) {
        int tentativas = 0;
        while (tentativas < 2000) {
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
                    idNavio[l][c] = proximoId;
                }
                proximoId++;
                return true;
            }
        }
        return false;
    }

    /*Identificar o navio q afundou*/
    private boolean verificarAfundamento(int linha, int coluna){
        int id = idNavio[linha][coluna];
        acertosNavio[id]++;

        if(acertosNavio[id] == tamanhoNavio[linha][coluna]){
            afundados++;
            pontos += BONUS_AFUNDAR;
            return true;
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
           if( verificarAfundamento(linha, coluna)){
               fimDoJogo();
               return ResultadoTiro.AFUNDADO;
           }
           fimDoJogo();
           return ResultadoTiro.ACERTO;
        }
        fimDoJogo();
        return ResultadoTiro.AGUA;
    }

    private void fimDoJogo(){
        if(afundados == totNavios){
            venceu = true;
        }else if(tirosUsados >=tiros){
            perdeu = true;
        }
    }
    public int obterTamanhoNavio(int linha, int coluna) {
        return tamanhoNavio[linha][coluna];
    }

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
    public int obterNaviosAfundados() {
        return afundados;
    }
    public int obterTotalNavios() {
        return totNavios;
    }
}