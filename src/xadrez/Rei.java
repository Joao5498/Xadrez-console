package xadrez;
import tabuleiro.Cor;
import tabuleiro.Peca;
import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;

public class Rei extends Peca {
    public Rei(Tabuleiro tab, Cor cor) {
        super(tab, cor);
    }

    @Override
    public String toString() {
        return "R";
    }

    private boolean podeMover(Posicao pos){
        Peca p = tab.peca(pos);
        return p == null || p.cor != this.cor;

    }

    @Override
    public boolean [][] movimentosPossiveis(){
        boolean mat [][] = new boolean[tab.linhas][tab.colunas];
        Posicao pos = new Posicao(0,0);

        //acima
        pos.definirValores(pos.linha - 1, pos.coluna + 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }
        //ne
        pos.definirValores(pos.linha -1, pos.coluna);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }
        //direita
        pos.definirValores(pos.linha, pos.coluna + 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }//se
        pos.definirValores(pos.linha + 1, pos.coluna + 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }//abaixo
        pos.definirValores(pos.linha + 1, pos.coluna);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }//so
        pos.definirValores(pos.linha + 1, pos.coluna - 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }//esquerda
        pos.definirValores(pos.linha, pos.coluna - 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }//no
        pos.definirValores(pos.linha - 1, pos.coluna - 1);
        if(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
        }
        return mat;
    }
}
