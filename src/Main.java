import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
    // var
        Scanner input= new Scanner(System.in);
        Random r =new Random();
        String playerChoice ;
        String computerChoice;

        int playerScore=0;
        int computerScore=0;
        String [] choices ={"rock","paper","scissor"};
        String playAgain = "yes";
        System.out.println("welcome to the old but gold game Rock Paper Scissor!");
      do {
          System.out.println("****************************************************");
          System.out.print("Choose rock , paper or scissor:");
// input from the user which will be dirc. to lower case
          playerChoice= input.nextLine().toLowerCase();


          if ( !playerChoice.equals("rock")
                  &&!playerChoice.equals("paper")
                  &&!playerChoice.equals("scissor")){
              System.out.println("invalid choice");
              continue;// in case of invalid choice (skip the itration)
          }

          computerChoice= choices[r.nextInt(3)];
          System.out.println("the Computer choice: "+computerChoice);

          if (computerChoice.equals(playerChoice)){
              System.out.println("its a tie!");
          }
          else if (playerChoice.equals("rock")&&computerChoice.equals("scissor")||
                  playerChoice.equals("paper")&&computerChoice.equals("rock")||
                  playerChoice.equals("scissor")&&computerChoice.equals("paper")){
              System.out.println("you win!");
              playerScore++;

          }else if (playerChoice.equals("rock")&&computerChoice.equals("paper")||
                  playerChoice.equals("paper")&&computerChoice.equals("scissor")||
                  playerChoice.equals("scissor")&&computerChoice.equals("rock")){
              System.out.println("you lose!");
              computerScore++;
          }
          System.out.println("do u wanna try again ? yes or no ");
          playAgain= input.nextLine().toLowerCase();
         }while (playAgain.equals("yes"));
        System.out.println("final Score is : "+playerScore+"-"+ computerScore);
        if(playerScore>computerScore){
            System.out.println("you are the Winner Wuhu!");
        }else if (playerScore<computerScore){
            System.out.println("you losed!");
        }
        else{
            System.out.println("its a tie ");
        }
        System.out.println("Good Bye See u soon!");



        input.close();

}  }