//#Desafio 01

//public class Main {
//    public static void main(String[] args) {
//
//        double nota1 = 8.0;
//        double nota2 = 7.0;
//        double nota3 = 9.0;
//
//        double media = (nota1 + nota2 + nota3) / 3;
//
//        System.out.println("Média: " + media);
//    }
//}

//O erro se encontra na linha 8. A falta dos Parênteses () faz com que o programa divida a variavel "nota3" e some todo o restante. Com as Parênteses, o programa apenas soma e depois divide.

//Cearios de teste

//#1

//public class Main {
//    public static void main(String[] args) {
//
//        double nota1 = 8.0;
//        double nota2 = 7.0;
//        double nota3 = 9.0;
//
//        double media = nota1 + nota2 + nota3 / 3;
//
//        System.out.println("Média: " + media);
//    }
//}

//Resultado = 18

//#2

//public class Main {
//    public static void main(String[] args) {
//
//        double nota1 = 8.0;
//        double nota2 = 7.0;
//        double nota3 = 9.0;
//
//        double media = nota1 + nota2 + nota3;
//
//        System.out.println("Média: " + media);
//    }
//}

//Resultado = 24

//#3

//public class Main {
//    public static void main(String[] args) {
//
//        double nota1 = 8.0;
//        double nota2 = 7.0;
//        double nota3 = 9.0;
//
//        double media = (nota1 + nota2 + nota3) / 3;
//
//        System.out.println("Média: " + media);
//    }
//}

//Resultado = 8

//#Desafio 02

//public class Main {
//    public static void main(String[] args) {
//
//        double media = 6;
//
//        if (media >= 7) {
//            System.out.println("Aprovado");
//        } else if (media >= 5) {
//            System.out.println("Recuperação");
//        } else {
//            System.out.println("Reprovado");
//        }
//    }
//}

//O erro estava na troca das mensagens (Recuperação no lugar de Reprovado). No caso, se o aluno tira entre 5 e 6.9 ele seria levado para a recuperação, como deveria ser.

//Cenarios de teste

//#Cenario 1

//public class Main {
//    public static void main(String[] args) {
//
//        double media = 6.9;
//
//        if (media >= 7) {
//            System.out.println("Aprovado");
//        } else if (media >= 5) {
//            System.out.println("Recuperação");
//        } else {
//            System.out.println("Reprovado");
//        }
//    }
//}

//#Resultado 6.9 = Recuperação

//#Cenario 2

//public class Main {
//    public static void main(String[] args) {
//
//        double media = 8.5;
//
//        if (media >= 7) {
//            System.out.println("Aprovado");
//        } else if (media >= 5) {
//            System.out.println("Recuperação");
//        } else {
//            System.out.println("Reprovado");
//        }
//    }
//}

//#Resultado 8.5 = Aprovado

//#Cenario 3

//public class Main {
//    public static void main(String[] args) {
//
//        double media = 2.7;
//
//        if (media >= 7) {
//            System.out.println("Aprovado");
//        } else if (media >= 5) {
//            System.out.println("Recuperação");
//        } else {
//            System.out.println("Reprovado");
//        }
//    }
//}

//#Resultado 2.7 = Recuperação

//Desafio#3

//public class Main {
//    public static void main(String[] args) {
//
//        double valorCompra = 150.00;
//        double desconto = 10;
//
//        double valorFinal = valorCompra - (valorCompra *desconto / 100);
//
//        System.out.println("Valor final: R$ " + valorFinal);
//    }
//}

//O Cálculo de desconto estava sendo feito de maneira errada, fazendo com que o desconto fosse apenas de 0.1R$ para qualquer valor

//Cenarios de testes

//#1

//public class Main {
//    public static void main(String[] args) {
//
//        double valorCompra = 250.00;
//        double desconto = 15;
//
//        double valorFinal = valorCompra - (valorCompra *desconto / 100);
//
//        System.out.println("Valor final: R$ " + valorFinal);
//    }
//}
//
//Aumenta o valor do descoto e da Compra. Resultado: 212.5

//#2

//public class Main {
//    public static void main(String[] args) {
//
//        double valorCompra = 50.00;
//        double desconto = 0;
//
//        double valorFinal = valorCompra - (valorCompra *desconto / 100);
//
//        System.out.println("Valor final: R$ " + valorFinal);
//    }
//}

//O desconto esta zerado, pois o valor é muito baixo

//#3

//public class Main {
//    public static void main(String[] args) {
//
//        double valorCompra = 0;
//        double desconto = 10;
//
//        double valorFinal = valorCompra - (valorCompra *desconto / 100);
//
//        System.out.println("Valor final: R$ " + valorFinal);
//    }
//}

//Valor zerado e desconto 10. Resultado: 0


//Desafio 04

//import java.util.ArrayList;
//
//public class Main {
//    public static void main(String[] args) {
//
//        ArrayList<String> alunos = new ArrayList<>();
//
//        alunos.add("Ana");
//        alunos.add("Pedro");
//        alunos.add("Lucas");
//        alunos.add("Maria");
//
//        for (int i = 0; i < alunos.size(); i++) {
//            System.out.println(alunos.get(i));
//        }
//    }
//}

//A lista estava percorrendo além da capacidade maxima (4 nomes), resultando em erro no terminal