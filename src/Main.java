//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int nota1 = 8;
        int nota2 = 3;
        int nota3 = 5;
        int nota4 = 2;

        int media = (nota1+nota2+nota3+nota4)/4;

        System.out.println("Primeiro bimestre: " + nota1);
        System.out.println("Segundo bimestre: " + nota2);
        System.out.println("Terceiro bimestre: " + nota3);
        System.out.println("Quarto bimestre: " + nota4);
        System.out.println("Media geral: " + media);

        if( media >= 7){
            System.out.println("Aluno aprovado");
        } else if(media <7 && media >=5){
            System.out.println("Aluno de recuperação");
        } else {
            System.out.println("Aluno não atingiu a nota minima");
        }

    }
}