public class FilaPedidos {
    private No<Pedido> inicio;
    private No<Pedido> fim;

    public void enqueue(Pedido pedido) {
        No<Pedido> novoNo = new No<>(pedido);

        if (fim == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
    }

    public Pedido dequeue() {
        if (inicio == null) return null;
        Pedido removido = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        return removido;
    }

    public void printQueue() {
        No<Pedido> atual = inicio;
        System.out.println("Pedidos Pendentes: ");
        if (atual == null) System.out.println("Não há pedidos na fila!");
        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
    }

    public boolean isEmpty() {
        return inicio == null;
    }
}
