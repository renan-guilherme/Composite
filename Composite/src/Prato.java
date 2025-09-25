public class Prato implements Resultado {
    private String nome;

    public Prato(String nome) {
        this.nome = nome;
    }

    @Override
    public void mostrar() {
        System.out.println("1x " + nome);
    }
}




