// Produto final
class Carro {
    private String cor;
    private String motor;
    private int portas;

    // Construtor privado, só o Builder pode usar
    private Carro(Builder builder) {
        this.cor = builder.cor;
        this.motor = builder.motor;
        this.portas = builder.portas;
    }

    @Override
    public String toString() {
        return "Carro [cor=" + cor + ", motor=" + motor + ", portas=" + portas + "]";
    }

    // Classe Builder
    public static class Builder {
        private String cor;
        private String motor;
        private int portas;

        public Builder setCor(String cor) {
            this.cor = cor;
            return this;
        }

        public Builder setMotor(String motor) {
            this.motor = motor;
            return this;
        }

        public Builder setPortas(int portas) {
            this.portas = portas;
            return this;
        }

        public Carro build() {
            return new Carro(this);
        }
    }
}

// Uso
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro.Builder()
                .setCor("Preto")
                .setMotor("2.0 Turbo")
                .setPortas(4)
                .build();

        System.out.println(carro);
    }
}
