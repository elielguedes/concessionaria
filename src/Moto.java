class Moto extends Veiculo{
    private int cilindradas;

    public Moto(String modelo , String marca , int cilindradas, Motor motor){
        super(modelo , marca , motor);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas(){
        return cilindradas;
    }

    public void setCilindradas(int cilindradas){
        this.cilindradas = cilindradas;
    }
}