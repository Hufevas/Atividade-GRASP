/**
 * Controlador principal do sistema de pedidos.
 *
 * GRASP - CONTROLLER: PedidoController é responsável por receber e coordenar
 * as operações do sistema relacionadas a pedidos. Atua como fachada entre
 * a interface do usuário e o modelo de domínio.
 *
 * GRASP - LOW COUPLING: O controller não conhece detalhes de implementação
 * das classes de domínio, apenas coordena suas operações.
 *
 * GRASP - CREATOR: O controller cria Pedido porque é responsável por
 * coordenar esse processo de criação no contexto do sistema.
 */
class PedidoController {
    private Map<String, Produto> catalogoProdutos;
    private List<Pedido> pedidos;
    private int contadorPedidos;

    public PedidoController() {
        this.catalogoProdutos = new HashMap<>();
        this.pedidos = new ArrayList<>();
        this.contadorPedidos = 1;
        inicializarCatalogo();
    }

    /**
     * Inicializa o catálogo com produtos de exemplo
     */
    private void inicializarCatalogo() {
        catalogoProdutos.put("P001", new Produto("P001", "Mouse Gamer", 150.00));
        catalogoProdutos.put("P002", new Produto("P002", "Teclado Mecânico", 350.00));
        catalogoProdutos.put("P003", new Produto("P003", "Monitor 24\"", 800.00));
        catalogoProdutos.put("P004", new Produto("P004", "Webcam HD", 200.00));
        catalogoProdutos.put("P005", new Produto("P005", "Headset", 180.00));
    }

    /**
     * GRASP - CONTROLLER: Coordena a criação de um novo pedido.
     * GRASP - CREATOR: Cria a instância de Pedido.
     */
    public Pedido criarNovoPedido() {
        String numeroPedido = String.format("PED%04d", contadorPedidos++);
        Pedido pedido = new Pedido(numeroPedido);
        return pedido;
    }

    /**
     * GRASP - CONTROLLER: Coordena a adição de um item ao pedido,
     * validando a existência do produto.
     */
    public boolean adicionarItemAoPedido(Pedido pedido, String codigoProduto, int quantidade) {
        Produto produto = catalogoProdutos.get(codigoProduto);

        if (produto == null) {
            System.out.println("Erro: Produto não encontrado!");
            return false;
        }

        if (quantidade <= 0) {
            System.out.println("Erro: Quantidade deve ser maior que zero!");
            return false;
        }

        pedido.adicionarItem(produto, quantidade);
        return true;
    }

    /**
     * GRASP - CONTROLLER: Coordena a finalização e registro do pedido.
     */
    public void finalizarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PEDIDO FINALIZADO COM SUCESSO!");
        System.out.println("=".repeat(50));
        System.out.println(pedido);
        System.out.println("=".repeat(50) + "\n");
    }

    /**
     * Lista todos os produtos disponíveis
     */
    public void listarProdutos() {
        System.out.println("\n--- PRODUTOS DISPONÍVEIS ---");
        catalogoProdutos.values().forEach(System.out::println);
        System.out.println();
    }

    /**
     * Lista todos os pedidos realizados
     */
    public void listarPedidos() {
        System.out.println("\n--- HISTÓRICO DE PEDIDOS ---");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido realizado.");
        } else {
            pedidos.forEach(p -> System.out.println(p + "\n"));
        }
    }
}