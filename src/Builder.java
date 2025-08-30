

public class Builder {
    private String motor;
    private int portas;
    private boolean arCondicionado;
    private String cambio;


    public Builder motor(String motor){
        this.motor = motor;
        return this;
    }

    public Builder portas(int portas){
        this.portas = portas;
        return this;
    }

    public Builder arCondicionado(boolean arCondicionado){
        this.arCondicionado = arCondicionado;
        return this;
    }

    public Builder cambio(String cambio){
        this.cambio = cambio;
        return this;
    }

    public Carro build(){
        return new Carro(this);
    }

    public String getMotor() { return motor; }
    public int getPortas() { return portas; }
    public boolean isArCondicionado() { return arCondicionado; }
    public String getCambio() { return cambio; }

}
