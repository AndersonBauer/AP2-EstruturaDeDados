import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaDuplaMusicas playlist = new ListaDuplaMusicas();
        Scanner scan = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n Gerenciador de Musicas\n");
            System.out.println("1 - Proxima musica!");
            System.out.println("2 - Musica anterior!");
            System.out.println("3 - Tocar musica atual!");
            System.out.println("4 - Adicionar musica!");
            System.out.println("5 - Listar musicas!");
            System.out.println("6 - Ordenar playlist!");
            System.out.println("7 - Excluir musica!");
            System.out.println("0 - Sair!");
            System.out.println("ESCOLHA: ");
            opc = scan.nextInt();
            scan.nextLine();

            switch (opc){
                case 1:
                    playlist.proximaMusica();
                    break;
                case 2:
                    playlist.musicaAnterior();
                    break;
                case 3:
                    playlist.tocarMusicaAtual();
                    break;
                case 4:
                    System.out.println("Titulo: ");
                    String titulo = scan.nextLine();
                    System.out.println("Artista: ");
                    String artista = scan.nextLine();
                    System.out.println("Album: ");
                    String album = scan.nextLine();
                    System.out.println("Duração em segundos! ");
                    int duracao = scan.nextInt();
                    scan.nextLine();
                    System.out.println("1 - Adicionar no fim\n2 - Adicionar no Inicio\n3 - Adicionar na posição desejada");
                    int escolha = scan.nextInt();
                    scan.nextLine();
                    if (escolha == 1){
                        playlist.adicionarNoFim(new Musica(titulo, artista, album, duracao));
                        System.out.println("Musica adicionada!");
                    }else if(escolha == 2){
                        playlist.adicionarNoInicio(new Musica(titulo, artista, album, duracao));
                        System.out.println("Musica adicionada!");
                    }else if(escolha == 3){
                        System.out.println("Em qual posição deseja adicionar a musica? ");
                        int posicao = scan.nextInt();
                        scan.nextLine();
                        playlist.adicionarNaPosicao(new Musica(titulo, artista, album, duracao), posicao);
                        System.out.println("Musica adicionada!");
                    }

                    break;
                case 5:
                    playlist.listarMusicas();
                    break;
                case 6:
                    System.out.println("1 - Ordena por titulo || 2 - Ordenar por artista");
                    int criterio = scan.nextInt();
                    scan.nextLine();
                    playlist.ordenarPlaylist(criterio);
                    break;
                case 7:
                    System.out.println("1 - Excluir por posição\n2 - Excluir por titulo");
                    int excluir = scan.nextInt();
                    scan.nextLine();
                    if (excluir == 1){
                        System.out.println("Qual posição deseja remover? ");
                        int posicao = scan.nextInt();
                        scan.nextLine();
                        playlist.removerPorPosicao(posicao);
                    } else if (excluir == 2) {
                    System.out.println("Qual titulo deseja excluir? ");
                    String tituloEX = scan.nextLine();
                    playlist.removerPorTitulo(tituloEX);
                    }
                case 0:
                    System.out.println("Encerrando player!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opc != 0);


        FilaPedidos fila = new FilaPedidos();
        PilhaPedidos pilha = new PilhaPedidos();
        Scanner sc = new Scanner(System.in);
        int opcao, id = 1;

        do {
            System.out.println("Sistema de Pedidos da Cafeteria");
            System.out.println("1. Adicionar Novo Pedido!");
            System.out.println("2. Realizar o Pedido!");
            System.out.println("3. Cancelar Pedido!");
            System.out.println("4. Restaurar Pedido Cancelado!");
            System.out.println("5. Imprimir Pedidos Pendentes");
            System.out.println("6. Imprimir Pedidos Cancelados");
            System.out.println("0. Sair!");
            System.out.println("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    sc.nextLine();
                    System.out.print("Descrição do pedido: ");
                    String desc = sc.nextLine();
                    fila.enqueue(new Pedido (id++, desc));
                    System.out.println("Pedido adicionado!");
                    break;

                case 2:
                    Pedido atendido = fila.dequeue();
                    if (atendido == null)
                        System.out.println("Nao há pedidos!");
                    else
                        System.out.println("Pedido atendido!" + atendido);

                    break;

                case 3:
                    Pedido cancelado = fila.dequeue();
                    if (cancelado == null)
                        System.out.println("Não há pedidos para cancelamento!");
                    else {
                        pilha.push(cancelado);
                        System.out.println("Pedido cancelado!" + cancelado);
                    }
                    break;

                case 4:

                    Pedido restaurado = pilha.pop();
                    if (restaurado == null)
                        System.out.println("Não há pedido para restaurar!");
                    else {
                        fila.enqueue(restaurado);
                        System.out.println("Pedido restaurado!" + restaurado);
                    }
                    break;

                case 5:
                    fila.printQueue();
                    break;

                case 6:
                    pilha.printStack();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}