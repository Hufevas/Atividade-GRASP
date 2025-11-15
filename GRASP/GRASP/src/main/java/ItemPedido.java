/**
 * Representa um item dentro de um pedido (produto + quantidade).
 *
 * GRASP - HIGH COHESION: Responsável apenas por gerenciar a relação entre
 * produto e quantidade em um pedido, incluindo o cálculo do subtotal.
 *
 * GRASP - LOW COUPLING: Depende apenas da classe Produto, mantendo
 * acoplamento mínimo e necessário.
 */
class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    /**
     * GRASP - INFORMATION EXPERT: ItemPedido é o especialista em calcular
     * o subtotal, pois possui todas as informações necessárias (produto e quantidade).
     */
    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = R$ %.2f",
                produto.getNome(), quantidade, calcularSubtotal());
    }
}