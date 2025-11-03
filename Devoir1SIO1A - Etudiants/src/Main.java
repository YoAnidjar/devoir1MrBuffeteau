import java.text.DecimalFormat;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("4 : Exercice 4");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 4);

            switch(choix)
            {
                case 1 :
                    int nbKilometre;
                    double volume;
                    int poids;
                    double frais1;
                    double frais2;
                    double frais3;
                    double fraisTotal;

                    do{
                        System.out.println("Nombre de Kilometres : ");
                        nbKilometre = input.nextInt();
                    }while(nbKilometre<=0);

                    do{
                        System.out.println("Volume en m3  : ");
                        volume = input.nextDouble();
                    }while(volume<=0);

                    do{
                        System.out.println("Poids  : ");
                        poids = input.nextInt();
                    }while(poids<=0);



                    if(poids > 60)
                    {
                        frais1 = 50+ (poids-60);
                    }
                    else
                    {
                        frais1 = 50;
                    }


                    if(volume >= 1)
                    {
                        frais2 = 20;
                    }
                    else
                    {
                        frais2 = 0;
                    }

                    if(nbKilometre>100)
                    {
                        frais3 = (nbKilometre-100)/2;
                    }
                    else
                    {
                        frais3 = 0;
                    }

                    fraisTotal = frais1 + frais2 + frais3;

                    System.out.println("Les frais de ports sont de  : " + fraisTotal );


                    break;
                case 2 :
                    double investissement = 150;
                    double recette = 31;

                    recette = recette - 0,2* recette;


                    investissement = investissement - recette;



                    System.out.println("Année");

                    for(int i = 1 ; i++)
                    {
                        System.out.print( i+ "\n"+"     "+ recette);

                    }
                    System.out.print("Année"+"\n");






                    break;
                case 3 :



                    break;
                case 4 :
                    // pas eu le temps mais connai
                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}