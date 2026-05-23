import java.util.*;

class Veiculo {
    private String modelo;
    private String marca;
    private List<Motor> motor;

    public Veiculo(String modelo , String marca){
        this.modelo = modelo;
        this.marca = marca;
        this.motor = new ArrayList<>();
    }

    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public List<Motor> getMotor(){
        return motor;
    }

    public void addMotor(Motor m){
        motor.add(m);
    }

}