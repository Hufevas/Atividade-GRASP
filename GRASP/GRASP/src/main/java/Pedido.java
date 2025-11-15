/**
 * Representa um pedido completo com seus itens.
 *
 * GRASP - CREATOR: Pedido é responsável por criar instâncias de ItemPedido,
 * pois agrega ItemPedido, contém e registra ItemPedido.
 *
 * GRASP - INFORMATION EXPERT: Pedido é o especialista em calcular o total,
 * pois contém todos os itens necessários para esse cálculo.
 *
 * GRASP - HIGH COHESION: Todas as operações estão relacionadas ao gerenciamento
 * de um pedido específico.
 */
class Pedido {
    private String numeroPedido;
    private List<ItemPedido> itens;
    private LocalDateTime dataHora;

    public Pedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
        this.itens = new ArrayList<>();
        this.dataHora = LocalDateTime.now();
    }

    /**
     * GRASP - CREATOR: Pedido cria ItemPedido porque:
     * - Pedido contém/agrega ItemPedido
     * - Pedido registra ItemPedido
     * - Pedido tem os dados de inicialização para criar ItemPedido
     */
    public void adicionarItem(Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
    }

    /**
     * GRASP - INFORMATION EXPERT: Pedido conhece todos os itens,
     * logo é o especialista em calcular o total do pedido.
     */
    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(ItemPedido::calcularSubtotal)
                .sum();
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens); // Retorna cópia para proteger encapsulamento
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido: %s\n", numeroPedido));
        sb.append(String.format("Data/Hora: %s\n",
                dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));
        sb.append("Itens:\n");
        for (ItemPedido item : itens) {
            sb.append("  - ").append(item).append("\n");
        }
        sb.append(String.format("TOTAL: R$ %.2f", calcularTotal()));
        return sb.toString();
    }
}
