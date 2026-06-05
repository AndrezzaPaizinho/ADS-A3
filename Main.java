import java.util.ArrayList;
import java.util.Scanner;

class Colaborador {
    String nome;
    int matricula;
    String tipo;
    double comissao;
    double produtividade;

}

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Colaborador> colaboradores = new ArrayList<>();

        int opcao;
        do {
            System.out.println("----Menu----");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionario Comissionado");
            System.out.println("3 - Cadastrar Funcionario Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    Colaborador funcionarioPadrao = new Colaborador();
                    System.out.print("Nome: ");
                    funcionarioPadrao.nome = sc.nextLine();

                    System.out.print("Matrícula: ");
                    funcionarioPadrao.matricula = sc.nextInt();
                    
                    funcionarioPadrao.tipo = "Padrão";
                    funcionarioPadrao.produtividade = 0;
                    funcionarioPadrao.comissao = 0;

                    colaboradores.add(funcionarioPadrao);
                    System.out.println("Funcionario Padrão Cadastrado");
                    break;

                case 2:
                     Colaborador funcionarioComissionado = new Colaborador();

                     System.out.print("Nome:");
                     funcionarioComissionado.nome = sc.nextLine();
                     System.out.print("Matricula: ");
                     funcionarioComissionado.matricula = sc.nextInt();

                     System.out.print("Informe o valor das Vendas: ");
                     double valorVendas = sc.nextDouble();

                     System.out.print("Infome o percentual de comissão: ");
                     double percentualComissao = sc.nextDouble();

                     funcionarioComissionado.tipo = "Comissionado";
                     funcionarioComissionado.comissao = valorVendas * percentualComissao / 100;

                     colaboradores.add(funcionarioComissionado);
                     System.out.println("Funcionário comissionado cadastrado");
                     break;
                case 3:
                    Colaborador funcionarioProducao = new Colaborador();

                    System.out.print("Nome: ");
                    funcionarioProducao.nome = sc.nextLine();

                    System.out.print("Matrícula: ");
                    funcionarioProducao.matricula = sc.nextInt();

                    System.out.print("Informe a quantidade de peças: ");
                    int quantidadePecas = sc.nextInt();

                    System.out.print("Informe o valor por peça: ");
                    double valorPeca = sc.nextDouble();

                    funcionarioProducao.tipo = "Produção";
                    funcionarioProducao.comissao = 0;
                    funcionarioProducao.produtividade = quantidadePecas * valorPeca;

                    colaboradores.add(funcionarioProducao);

                    System.out.println("Funcionário produção cadastrado");
                    break;
                case 4:
                    System.out.println("----Folha de Pagamento----");

                    for (Colaborador colaborador : colaboradores){
                        double salarioFixo = 1500;
                        double salarioFinal = salarioFixo + colaborador.comissao + colaborador.produtividade;

                        System.out.println();
                        System.out.println("Nome: " + colaborador.nome);
                        System.out.println("Matrícula" + colaborador.matricula);
                        System.out.println("Tipo: " + colaborador.tipo);
                        System.out.println("Salário Fixo: " + salarioFixo);
                        System.out.println("Comissão: " + colaborador.comissao);
                        System.out.println("Produtividade: " + colaborador.produtividade);
                        System.out.println("Sal´rio Final: " + salarioFinal);

                    }
                    break;

                case 0:
                    System.out.println("Programa encerrado");
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
        } while (opcao !=0);
        sc.close();
    }
}