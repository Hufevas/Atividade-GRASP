/**
 * GRASP - HIGH COHESION: Esta classe tem uma única responsabilidade bem definida:
 * representar os dados e comportamentos de um produto. Todos os métodos e atributos
 * estão relacionados exclusivamente ao conceito de produto.
 */
class Produto {
    private String codigo;
    private String nome;
    private double preco;

    public Produto(String codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format("%s - %s: R$ %.2f", codigo, nome, preco);
    }
}