import java.util.*;

class Gerente {
    private String nome;
    private List<Veiculo> veiculo;
    private List<Boolean> Status;
    public Gerente(String nome){
        this.nome = nome;
        this.veiculo = new ArrayList<>();
        this.Status = new ArrayList<>();
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public List<Boolean> getStatus(){
        return Status;
    }

    public List<Veiculo> getVeiculo(){
        return veiculo;
    }

    public void aprovarVenda(Veiculo v, Boolean status){
        veiculo.add(v);
        Status.add(status);
    }

    @Override
    public String toString(){
        return "Gerente " + getNome();
    }
}
