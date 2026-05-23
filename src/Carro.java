class Carro  extends Veiculo{
    private int NumPort;

    public Carro(String modelo , String marca , int NumPort){
        super(modelo , marca);
        this.NumPort = NumPort;
    }

    public int getNumPort(){
        return NumPort;
    }

    public void setNumPort(int NumPort){
        this.NumPort = NumPort;
    }
}