import java.util.*;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome da concessionaria: ");
        String nameConce = sc.nextLine();

        Concessionaria cp = new Concessionaria(nameConce);

        System.out.println("Quantidade de veículos: ");
        int qtdVeiculo = sc.nextInt();
        sc.nextLine();

        // CADASTRO DOS VEÍCULOS
        for(int i = 0; i < qtdVeiculo; i++) {

            System.out.println("\nModelo do veículo:");
            String modelo = sc.nextLine();

            System.out.println("Marca:");
            String marca = sc.nextLine();

            System.out.println("1 - Carro | 2 - Moto");
            int tipo = sc.nextInt();
            sc.nextLine();

            System.out.println("Potência do motor:");
            String potencia = sc.nextLine();

            System.out.println("Tipo de combustível:");
            String combustivel = sc.nextLine();

            Motor motor = new Motor(potencia, combustivel);

            if(tipo == 1) {

                System.out.println("Quantidade de portas:");
                int portas = sc.nextInt();
                sc.nextLine();

                Carro c = new Carro(modelo, marca, portas);

                c.addMotor(motor);

                cp.addVeiculo(c);

            } else if(tipo == 2) {

                System.out.println("Cilindradas:");
                int cilindrada = sc.nextInt();
                sc.nextLine();

                Moto m = new Moto(modelo, marca, cilindrada);

                m.addMotor(motor);

                cp.addVeiculo(m);

            } else {

                System.out.println("Tipo inválido!");
            }
        }

        System.out.println("\nNome do gerente:");
        String nomeGerente = sc.nextLine();

        Gerente gerente = new Gerente(nomeGerente);

        System.out.println("\nInforme quantidade de vendas:");
        int qtdVendas = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < qtdVendas; i++) {

            Veiculo ve = cp.getVeiculo().get(i);

            System.out.println(
                    "Venda do veículo "
                            + ve.getModelo()
                            + " aprovada? (true/false)"
            );

            Boolean status = sc.nextBoolean();
            sc.nextLine();

            gerente.aprovarVenda(ve , status);
        }

        // RELATÓRIO FINAL
        System.out.println("\n===== RELATÓRIO FINAL =====");

        System.out.println("Concessionária: " + cp.getName());

        for(int i = 0; i < gerente.getVeiculo().size(); i++) {

            Veiculo ve = gerente.getVeiculo().get(i);

            Boolean status = gerente.getStatus().get(i);

            System.out.println("\nModelo: " + ve.getModelo());
            System.out.println("Marca: " + ve.getMarca());

            if(ve instanceof Carro) {

                Carro car = (Carro) ve;

                System.out.println("Tipo: Carro");
                System.out.println("Portas: " + car.getNumPort());

            } else if(ve instanceof Moto) {

                Moto moto = (Moto) ve;

                System.out.println("Tipo: Moto");
                System.out.println("Cilindradas: " + moto.getCilindradas());
            }

            System.out.println("Motores:");

            for(Motor mo : ve.getMotor()) {

                System.out.println("Potência: " + mo.getPower());
                System.out.println("Combustível: " + mo.getTipo());
            }

            System.out.println(
                    "Status da venda: "
                            + (status ? "APROVADA" : "REPROVADA")
            );
        }

        System.out.println("\nGerente: " + gerente.getNome());

        sc.close();
    }
}