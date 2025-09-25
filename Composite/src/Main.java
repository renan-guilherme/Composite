public class Main {
    public static void main(String[] args) {
        Resultado meuPrato1 = new Prato("Hamburger");
        Resultado meuPrato2 = new Prato("Batata Frita");
        Resultado minhaBebida = new Bebida("Refrigerante");


        Combo meuCombo = new Combo("Combo base");
        meuCombo.adicionar(meuPrato1);
        meuCombo.adicionar(meuPrato2);

        Combo meuCombo2 = new Combo("Combo + Refrigerante");
        meuCombo2.adicionar(minhaBebida);
        meuCombo2.adicionar(meuCombo);


        meuCombo2.mostrar();
    }
}


