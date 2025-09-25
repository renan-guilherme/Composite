import java.util.ArrayList;
import java.util.List;

public class Combo implements Resultado {
    private List<Resultado> pratos = new ArrayList<>();
    private String nome;

    public Combo(String nome) {
        this.nome = nome;
    }

    public void adicionar(Resultado resultado) {
        pratos.add(resultado);

    }

    public void remover(Resultado resultado) {
        pratos.remove(resultado);
    }

    @Override
    public void mostrar() {
        System.out.println("Combo: " + nome);
        for (Resultado resultado : pratos) {
            resultado.mostrar();
        }
    }
}


