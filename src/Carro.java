

public class Carro {
    private String motor;
    private int portas;
    private boolean arCondicionado;
    private String cambio;


    public Carro(Builder builder){
        this.motor = builder.motor;
        this.portas = builder.portas;
        this.arCondicionado = builder.arCondicionado;
        this.cambio = builder.cambio;
    }

    @Override
    public String toString(){
        return "Carro [motor=" + motor + ", portas=" + portas +
                ", arCondicionado=" + arCondicionado + ", cambio" + cambio +  "]";
    }





}
