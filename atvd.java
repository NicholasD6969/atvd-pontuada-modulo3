import java.util.Scanner;

public class atvd {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        int op = 0;
        int [] aviao = new int  [4];
        int [] assentos = new int  [4];
        
        
        boolean aviaoCadastrado = false;
        boolean assentoCadastrado = false;
        
        String[][] passageirosNome = new String[aviao.length][20];
        int[] passageirosCount = new int[aviao.length];
        int totalPassageiros = 0;

            while (op != 6) {
                System.out.println("Sweet Flight");
                System.out.println("1- Registrar avião");
                System.out.println("2- Registrar quantitativo de assentos disponíveis");
                System.out.println("3- Reservar passagem aérea");
                System.out.println("4- Realizar Consulta por avião");
                System.out.println("5- Realizar Consulta por passageiro");
                System.out.println("6- Encerrar");
                System.out.print("Escolha uma opção: ");
                int cn = sc.nextInt();
                op = cn;
                
                switch (cn) {
                    case 1:
                        if (aviaoCadastrado) {
                            System.out.println("Avião já cadastrado.");
                        } else {
                            for (int i = 0; i < aviao.length; i++) {
                                System.out.print("Digite o número do avião " + (i + 1) + ": ");
                                aviao[i] = sc.nextInt();
                            }
                            aviaoCadastrado = true;
                        }
                        break;
                    case 2:
                        if (!aviaoCadastrado) {
                            System.out.println("Cadastre os aviões primeiro.");
                        } else if (assentoCadastrado) {
                            System.out.println("Assentos já cadastrados.");
                        } else {
                            for (int i = 0; i < assentos.length; i++) {
                                System.out.print("Digite a quantidade de assentos disponíveis para o avião " + aviao[i] + ": ");
                                assentos[i] = sc.nextInt(); 
                            }
                            assentoCadastrado = true;
                        }
                        break;
                    case 3:
                        if (!aviaoCadastrado || !assentoCadastrado) {
                            System.out.println("Cadastre os aviões e assentos primeiro.");
                        } else {
                            System.out.print("Digite o número do avião para reservar: ");
                            int numAviao = sc.nextInt();
                            int indexAviao = -1;
                            
                            for (int i = 0; i < aviao.length; i++) {
                                if (aviao[i] == numAviao) {
                                    indexAviao = i;
                                    break;
                                }
                            }
                            
                            if (indexAviao == -1) {
                                System.out.println("Avião não encontrado.");
                            } else if (passageirosCount[indexAviao] >= assentos[indexAviao]) {
                                System.out.println("Não há mais assentos disponíveis para este avião.");
                            } else {
                                System.out.print("Digite o nome do passageiro: ");
                                String nomePassageiro = sc.next();
                                passageirosNome[indexAviao][passageirosCount[indexAviao]] = nomePassageiro;
                                passageirosCount[indexAviao]++;
                                totalPassageiros++;
                                System.out.println("Passagem reservada para " + nomePassageiro + " no avião " + numAviao);
                            }
                        }
                        break;
                    case 4:
                        if (!aviaoCadastrado) {
                            System.out.println("Cadastre os aviões primeiro.");
                        } else {
                            System.out.print("Digite o número do avião para consulta: ");
                            int numAviaoConsulta = sc.nextInt();
                            int indexAviaoConsulta = -1;
                            
                            for (int i = 0; i < aviao.length; i++) {
                                if (aviao[i] == numAviaoConsulta) {
                                    indexAviaoConsulta = i;
                                    break;
                                }
                            }
                            
                            if (indexAviaoConsulta == -1) {
                                System.out.println("Avião não encontrado.");
                            } else {
                                System.out.println("Passageiros no avião " + numAviaoConsulta + ":");
                                for (int j = 0; j < passageirosCount[indexAviaoConsulta]; j++) {
                                    System.out.println("- " + passageirosNome[indexAviaoConsulta][j]);
                                }
                            }
                        }
                        break;
                    case 5:
                        if (totalPassageiros == 0) {
                            System.out.println("Nenhum passageiro registrado.");
                        } else {
                            System.out.print("Digite o nome do passageiro para consulta: ");
                            String nomePassageiroConsulta = sc.next();
                            boolean encontrado = false;
                            
                            for (int i = 0; i < aviao.length; i++) {
                                for (int j = 0; j < passageirosCount[i]; j++) {
                                    if (passageirosNome[i][j].equalsIgnoreCase(nomePassageiroConsulta)) {
                                        System.out.println(nomePassageiroConsulta + " está reservado no avião " + aviao[i]);
                                        encontrado = true;
                                        break;
                                    }
                                }
                                if (encontrado) break;
                            }
                            
                            if (!encontrado) {
                                System.out.println("Passageiro não encontrado.");
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Encerrando o programa.");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            }
            sc.close();
        }}