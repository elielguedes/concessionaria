class Motor {
    private String power;
    private String tipo;

    public Motor(String power , String tipo){
        this.power = power;
        this.tipo = tipo;
    }

    public String getPower(){
        return power;
    }

    public void setPower(String power){
        this.power = power;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

}
