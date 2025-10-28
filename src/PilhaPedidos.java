public class PilhaPedidos {
    private No<Pedido> topo;

    public void push(Pedido pedido) {
        No<Pedido> novoNo = new No<>(pedido);
        novoNo.proximo = topo;
        topo = novoNo;
    }

    public Pedido pop() {
        if (topo == null) return null;
        Pedido removido = topo.dado;
        topo = topo.proximo;
        return removido;
    }

    public void printStack() {
        No<Pedido> atual = topo;
        System.out.println("Pedido Cancelado: ");
        if (atual == null) System.out.println("Não há pedido cancelado!");
        while (atual != null) {
            System.out.println(atual.dado);
            atual = atual.proximo;
        }
    }

    public boolean isEmpty() {
        return topo == null;
    }
}
