package xadrez;

import tabuleiro.Cor;
import tabuleiro.Peca;
import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;

public class Torre extends Peca {

    public Torre(Tabuleiro tab, Cor cor) {
        super(tab, cor);
    }

    @Override
    public String toString(){
        return "T";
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
        pos.definirValores(pos.linha - 1, pos.coluna);
        while(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
            if(tab.peca(pos) != null && tab.peca(pos).cor != this.cor){
                break;
            }
            pos.linha -= 1;
        }
        //direita
        pos.definirValores(pos.linha, pos.coluna + 1);
        while(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
            if(tab.peca(pos) != null && tab.peca(pos).cor != this.cor){
                break;
            }
            pos.coluna += 1;
        }//abaixo
        pos.definirValores(pos.linha + 1, pos.coluna);
        while(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
            if(tab.peca(pos) != null && tab.peca(pos).cor != this.cor){
                break;
            }
            pos.linha += 1;
        }//esquerda
        pos.definirValores(pos.linha, pos.coluna -1);
        while(tab.posicaoValida(pos) && podeMover(pos)){
            mat[pos.linha][pos.coluna] = true;
            if(tab.peca(pos) != null && tab.peca(pos).cor != this.cor){
                break;
            }
            pos.coluna -= 1;
        }
        return mat;
    }
}
