public class ListaDuplaMusicas {
    private NoDuplo primeiro;
    private NoDuplo ultimo;
    private NoDuplo atual;

    public void adicionarNoFim(Musica musica){
        NoDuplo novo = new NoDuplo(musica);
        if (primeiro == null){
            primeiro = ultimo = novo;
        }else{
            ultimo.proximo = novo;
            novo.anterior = ultimo;
            ultimo = novo;
        }
    }

    public void adicionarNaPosicao(Musica musica, int posicao){
        if (posicao <= 1){
            adicionarNoInicio(musica);
            return;
        }
        NoDuplo novo = new NoDuplo(musica);
        NoDuplo atual = primeiro;
        int contador = 1;

        while (atual != null && contador < posicao - 1){
            atual = atual.proximo;
            contador++;
        }
        if(atual == null || atual.proximo == null){
            adicionarNoFim(musica);
        }else{
            novo.proximo = atual.proximo;
            novo.anterior = atual;
            atual.proximo.anterior = novo;
            atual.proximo = novo;
        }
    }

    public void adicionarNoInicio(Musica musica){
        NoDuplo novo = new NoDuplo(musica);
        if (primeiro == null){
            primeiro = ultimo = novo;
        }else{
            novo.proximo = primeiro;
            primeiro.anterior = novo;
            primeiro = novo;
        }
    }

    public void listarMusicas(){
        NoDuplo atual = primeiro;
        if(atual == null){
            System.out.println("Nenhuma musica na playlist!"); return;
        }
        System.out.println("Playlist:");
        while (atual != null){
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
    }

    public void tocarMusicaAtual(){
        if (atual == null){
            atual = primeiro;
        }
        if (atual == null){
            System.out.println("Nenhuma musica para tocar!");
        }else{
            System.out.println("Tocando agora " + atual.dado);
        }
    }

    public void proximaMusica(){
        if (atual != null && atual.proximo != null){
            atual = atual.proximo;
            tocarMusicaAtual();
        }else{
            System.out.println("Não há musica para tocar!");
        }
    }

    public void musicaAnterior(){
        if (atual != null && atual.anterior != null){
            atual = atual.anterior;
            tocarMusicaAtual();
        }else{
            System.out.println("Não há musica anterior!");
        }
    }
    public void ordenarPlaylist(int criterio){
        if (primeiro == null || primeiro.proximo == null){
            System.out.println("Não há musica suficientes para ordenar!");
            return;
        }
        boolean trocou;
        do {
            trocou = false;
            NoDuplo atual = primeiro;
            while (atual.proximo != null){
                boolean precisaTrocar = false;
                if(criterio == 1){
                    if(atual.dado.titulo.compareToIgnoreCase(atual.proximo.dado.titulo) > 0){
                        precisaTrocar = true;
                    }
                }else if(criterio == 2){
                    if(atual.dado.artista.compareToIgnoreCase(atual.proximo.dado.artista) > 0){
                        precisaTrocar = true;
                    }
                }
                if(precisaTrocar){
                    Musica temp = atual.dado;
                    atual.dado = atual.proximo.dado;
                    atual.proximo.dado = temp;
                    trocou = true;
                }
                atual = atual.proximo;
            }
        }while (trocou);
        System.out.println("Playlist ordenada com sucesso!");
    }

    public void removerPorTitulo(String titulo){
        NoDuplo atual = primeiro;
        while (atual != null){
            if(atual.dado.titulo.equalsIgnoreCase(titulo)){
                if(atual == primeiro){
                    primeiro = atual.proximo;
                    if(primeiro != null) primeiro.anterior = null;
                }else if(atual == ultimo){
                    ultimo = atual.proximo;
                    if(ultimo != null) ultimo.proximo = null;
                }else{
                    atual.anterior.proximo = atual.proximo;
                    atual.proximo.anterior = atual.anterior;
                }
                System.out.println("Musica \"" + titulo + "\" removida");
                return;
            }
            atual = atual.proximo;
        }
        System.out.println("Musica \"" + titulo + "\" não encontrada");
    }

    public void removerPorPosicao(int posicao){
        if ( primeiro == null){
            System.out.println("A playlist está vazia");
            return;
        }
        if(posicao <= 1){
            System.out.println("Musica \"" + primeiro.dado.titulo + "\" removido");
            primeiro = primeiro.proximo;
            if(primeiro != null) primeiro.anterior = null;
            else ultimo = null;
            return;
        }
        NoDuplo atual = primeiro;
        int contador = 1;

        while (atual != null && contador < posicao){
            atual = atual.proximo;
            contador++;
        }
        if(atual == null){
            System.out.println("Posição inválida");
        }else{
            System.out.println("Musica \"" + atual.dado.titulo + "\" removido");
            if(atual == ultimo){
                ultimo = atual.anterior;
                if(ultimo != null) ultimo.proximo = null;
            }else{
                atual.anterior.proximo = atual.proximo;
                atual.proximo.anterior = atual.anterior;
            }
        }
    }
}
