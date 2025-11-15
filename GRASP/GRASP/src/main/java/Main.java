import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

    public class Main {

        public static void main(String[] args) {
            /**
             * GRASP - CONTROLLER: Toda interação com o sistema passa pelo controller,
             * que coordena as operações sem expor a complexidade interna.
             */
            PedidoController controller = new PedidoController();

            // Demonstração do sistema
            System.out.println("===== SISTEMA DE GERENCIAMENTO DE PEDIDOS =====\n");

            // Lista produtos disponíveis
            controller.listarProdutos();

            // Cria primeiro pedido
            System.out.println("--- Criando Pedido 1 ---");
            Pedido pedido1 = controller.criarNovoPedido();
            controller.adicionarItemAoPedido(pedido1, "P001", 2);  // 2 Mouses
            controller.adicionarItemAoPedido(pedido1, "P003", 1);  // 1 Monitor
            controller.finalizarPedido(pedido1);

            // Cria segundo pedido
            System.out.println("--- Criando Pedido 2 ---");
            Pedido pedido2 = controller.criarNovoPedido();
            controller.adicionarItemAoPedido(pedido2, "P002", 1);  // 1 Teclado
            controller.adicionarItemAoPedido(pedido2, "P004", 1);  // 1 Webcam
            controller.adicionarItemAoPedido(pedido2, "P005", 2);  // 2 Headsets
            controller.finalizarPedido(pedido2);

            // Testa validação
            System.out.println("--- Testando Validações ---");
            Pedido pedido3 = controller.criarNovoPedido();
            controller.adicionarItemAoPedido(pedido3, "P999", 1);  // Produto inexistente
            controller.adicionarItemAoPedido(pedido3, "P001", -5); // Quantidade inválida

            // Lista histórico
            controller.listarPedidos();
        }
    }

/**
 * ==================== RESUMO DOS PADRÕES GRASP APLICADOS ====================
 *
 * 1. CREATOR (Criador)
 *    - Pedido cria ItemPedido (Pedido agrega e contém ItemPedido)
 *    - PedidoController cria Pedido (Controller coordena o processo de criação)
 *
 * 2. CONTROLLER (Controlador)
 *    - PedidoController coordena todas as operações do sistema
 *    - Atua como intermediário entre interface e modelo de domínio
 *    - Delega responsabilidades às classes apropriadas
 *
 * 3. LOW COUPLING (Baixo Acoplamento)
 *    - ItemPedido depende apenas de Produto
 *    - Classes comunicam-se através de interfaces bem definidas
 *    - Controller não conhece detalhes internos das classes de domínio
 *
 * 4. HIGH COHESION (Alta Coesão)
 *    - Cada classe tem responsabilidade única e bem definida
 *    - Produto: dados do produto
 *    - ItemPedido: item do pedido e seu subtotal
 *    - Pedido: gerenciamento de itens e cálculo de total
 *    - PedidoController: coordenação de operações
 *
 * 5. INFORMATION EXPERT (Especialista da Informação)
 *    - ItemPedido calcula subtotal (tem produto e quantidade)
 *    - Pedido calcula total (tem todos os itens)
 *
 * ==================== BENEFÍCIOS DA APLICAÇÃO ====================
 *
 * - Código mais manutenível e extensível
 * - Facilita testes unitários
 * - Reduz duplicação de código
 * - Melhora a organização e legibilidade
 * - Facilita mudanças futuras no sistema
 */

