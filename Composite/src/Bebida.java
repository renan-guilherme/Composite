public class Bebida implements Resultado {
    private String nome;

    public Bebida(String nome) {
        this.nome = nome;
    }

    @Override
    public void mostrar() {
        System.out.println("1x " + nome);
    }
}
