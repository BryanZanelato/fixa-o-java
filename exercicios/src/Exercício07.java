abstract class Veiculo {
    public abstract void listarVerificacoes();
    public abstract void ajustar();
    public abstract void limpar();
}

class Bicicleta extends Veiculo {
    @Override public void listarVerificacoes() { System.out.println("Verificando bike"); }
    @Override public void ajustar() { System.out.println("Ajustando bike"); }
    @Override public void limpar() { System.out.println("Limpando bike"); }
}

class Automovel extends Veiculo {
    @Override public void listarVerificacoes() { System.out.println("Verificando motor do carro"); }
    @Override public void ajustar() { System.out.println("Ajustando injeção"); }
    @Override public void limpar() { System.out.println("Limpando lataria"); }
    public void mudarOleo() { System.out.println("Oleo trocado"); }
}

class Oficina {
    public Veiculo proximo() {
        return (Math.random() > 0.5) ? new Automovel() : new Bicicleta();
    }
    public void manutencao(Veiculo v) {
        v.listarVerificacoes();
        v.ajustar();
        v.limpar();
        if (v instanceof Automovel) {
            ((Automovel) v).mudarOleo();
        }
    }
}

public class Exercício07 {
    public static void main(String[] args) {
        Oficina of = new Oficina();
        Veiculo v = of.proximo();
        System.out.println("Iniciando manutencao em: " + v.getClass().getSimpleName());
        of.manutencao(v);
    }
}