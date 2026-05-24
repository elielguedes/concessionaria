
class Veiculo {
    private String modelo;
    private String marca;
    private Motor motor;

    public Veiculo(String modelo , String marca , Motor motor){
        this.modelo = modelo;
        this.marca = marca;
        this.motor = motor;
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

    public Motor getMotor(){
        return motor;
    }

}