import java.util.*;

class Concessionaria {
    private List<Veiculo> veiculo;
    private String name;
    public Concessionaria(String name){
        this.name = name;
        this.veiculo = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public List<Veiculo> getVeiculo(){
        return veiculo;
    }

    public void addVeiculo(Veiculo v){
        veiculo.add(v);
    }
}
