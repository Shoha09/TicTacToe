
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

// about the project
// CONSOLE TIC TAC TOE WHERE YOU TYPE NUMS TO PLAY

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

          String areaN1 = " "; String areaN2 = " "; String areaN3 = " ";
          String areaN4 = " "; String areaN5 = "5"; String areaN6 = " ";
          String areaN7 = " "; String areaN8 = " "; String areaN9 = " ";

          int firsthod;   int secondhod; int thirsthod;
          int fourthhod;  int fifthhod;  int sixthhod;
          int seventhhod; int eighthhod; int ninthhod;

          String n1 = "1"; String n2 = "2"; String n3 = "3";
          String n4 = "4";                  String n6 = "6";
          String n7 = "7"; String n8 = "8"; String n9 = "9";

          String s1 = "↘"; String s2 = "↓"; String s3 = "↙";
          String s4 = "→";                  String s6 = "←";
          String s7 = "↗"; String s8 = "↑"; String s9 = "↖";

          System.out.println("\nКомпания SosiskaVTeste представлет\n Игра разрабона в сотрудничестве\n  с инди-разработчиком ShohaSj\n");
          System.out.println("||0X0X0X0X0X0X0X0X0X0X0X0X0X0X0||");
          System.out.println("||X0X0X\\---Tic Tac Toe---/0X0X0||\n||0X0X0X|-----GAME------|0X0X0X||\n||X0X0X/----presents!----\\0X0X0||");
          System.out.println("||0X0X0X0X0X0X0X0X0X0X0X0X0X0X0||\n");

          System.out.println("Everybody knows how to play Tic Tac Toe,\n so i don't think that somebody needs\n  explaination of how to play it :D\n");
          System.out.println("So, choose who starts first!\nX Player or 0 Player?\n  if player X starts first, print - 1\n  if player 0 starts first, print - 2");

          int FirstL = scanner.nextInt();
          FirstL = Integer.parseInt(String.valueOf(FirstL));

          if (FirstL > 2 || FirstL < 1) {
              while (FirstL > 2 || FirstL < 1) {
                  System.out.println("What did i said to you? Right, one or two.");
                  FirstL = scanner.nextInt();
              }
          }

          String beginL;
          String fm = "";

          if(FirstL == 1) {
              System.out.println("X starts first!");
              beginL = "X";
              fm = "X";
          }
          if(FirstL == 2) {
              System.out.println("0 starts first!");
              beginL = "0";
              fm = "0";
          }

        boolean xWon = false;
        boolean oWon = false;
        boolean Draw = false;

        int movesleft = 9;

        boolean GameEnd = false;

        int hod;
        ArrayList<Integer> usedmoves = new ArrayList<>();
        String DrawLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
        String xWonLine = "";
        String oWonLine = "";

        Xwins xwins = new Xwins();
        Owins owins = new Owins();
        Draw draw = new Draw();

        while(true) {

            if(xWon == true) {
                System.out.println(xWonLine);
                System.out.println("Player X won!");
                break;
            }
            if(oWon == true) {
                System.out.println(oWonLine);
                System.out.println("Player 0 won!");
                break;
            }
            if(movesleft <= 0) {
                System.out.println("                               ");
                System.out.println("               "+n2+"               ");
                System.out.println("     "+n1+"         "+s2+"         "+n3+"     ");
                System.out.println("        "+s1+"             "+s3+"        ");
                System.out.println("           "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"           ");
                System.out.println("          ━━━+━━━+━━━          ");
                System.out.println("  "+n4+"  "+s4+"     "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"     "+s6+"  "+n6+"  ");
                System.out.println("          ━━━+━━━+━━━          ");
                System.out.println("           "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"           ");
                System.out.println("        "+s7+"              "+s9+"       ");
                System.out.println("     "+n7+"         "+s8+"         "+n9+"     ");
                System.out.println("               "+n8+"               ");
                System.out.println("                               ");
                System.out.println("Draw. No one won!");
                break;
            }

            System.out.println("                               ");
            System.out.println("               "+n2+"               ");
            System.out.println("     "+n1+"         "+s2+"         "+n3+"     ");
            System.out.println("        "+s1+"             "+s3+"        ");
            System.out.println("           "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"           ");
            System.out.println("          ━━━+━━━+━━━          ");
            System.out.println("  "+n4+"  "+s4+"     "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"     "+s6+"  "+n6+"  ");
            System.out.println("          ━━━+━━━+━━━          ");
            System.out.println("           "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"           ");
            System.out.println("        "+s7+"              "+s9+"       ");
            System.out.println("     "+n7+"         "+s8+"         "+n9+"     ");
            System.out.println("               "+n8+"               ");
            System.out.println("                               ");
            if(movesleft != 9) {
                if (fm.equals("X")) {
                    System.out.println("The X Players turn!");
                }
                if (fm.equals("0")) {
                    System.out.println("The 0 Players turn!");
                }
            }
            System.out.print("Choose one area by printing one of this nums: ");
            hod = scanner.nextInt();

            boolean dexistingnum = true;
            int x = 0;
            if(usedmoves.size() > 0) {
                while (dexistingnum) {
                    if (usedmoves.get(x) == hod) {
                        System.out.println("This area is already used, please try another one.");
                        hod = scanner.nextInt();
                        x = 0;
                    } else if(x + 1 < usedmoves.size()){
                        x++;
                    }else {
                        break;
                    }
                }
            }

            if(hod == 1) {
                if(fm.equals("X")) {
                    areaN1 = "X";
                    n1 = " ";
                    s1 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN1 = "\uD801\uDCC2";
                    n1 = " ";
                    s1 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 2) {
                if(fm.equals("X")) {
                    areaN2 = "X";
                    n2 = " ";
                    s2 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN2 = "\uD801\uDCC2";
                    n2 = " ";
                    s2 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 3) {
                if(fm.equals("X")) {
                    areaN3 = "X";
                    n3 = " ";
                    s3 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN3 = "\uD801\uDCC2";
                    n3 = " ";
                    s3 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 4) {
                if(fm.equals("X")) {
                    areaN4 = "X";
                    n4 = " ";
                    s4 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN4 = "\uD801\uDCC2";
                    n4 = " ";
                    s4 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 5) {
                if(fm.equals("X")) {
                    areaN5 = "X";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN5 = "\uD801\uDCC2";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 6) {
                if(fm.equals("X")) {
                    areaN6 = "X";
                    n6 = " ";
                    s6 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN6 = "\uD801\uDCC2";
                    n6 = " ";
                    s6 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 7) {
                if(fm.equals("X")) {
                    areaN7 = "X";
                    n7 = " ";
                    s7 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN7 = "\uD801\uDCC2";
                    n7 = " ";
                    s7 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 8) {
                if(fm.equals("X")) {
                    areaN8 = "X";
                    n8 = " ";
                    s8 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN8 = "\uD801\uDCC2";
                    n8 = " ";
                    s8 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else if(hod == 9) {
                if(fm.equals("X")) {
                    areaN9 = "X";
                    n9 = " ";
                    s9 = " ";
                    fm = "0";
                    usedmoves.add(hod);
                    movesleft--;
                }else if(fm.equals("0")) {
                    areaN9 = "\uD801\uDCC2";
                    n9 = " ";
                    s9 = " ";
                    fm = "X";
                    usedmoves.add(hod);
                    movesleft--;
                }
            }
            else {
                System.out.println("Such an Area doesn't exist. Please, try again.");
                //hod = scanner.nextInt();
            }
            if(areaN1.equals("X") && areaN4.equals("X") && areaN7.equals("X")) {
                xWonLine = "                               \n  "+"┃"+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+"┃"+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"┃"+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                xWon = true;
            }
            if(areaN2.equals("X") && areaN5.equals("X") && areaN8.equals("X")) {
                xWonLine = "                               \n  "+areaN1+" ┃ "+"┃"+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"┃"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+"┃"+" ┃ "+areaN9+"  \n                               \n";
                xWon = true;
            }
            if(areaN3.equals("X") && areaN6.equals("X") && areaN9.equals("X")) {
                xWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+"┃"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+"┃"+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+"┃"+"  \n                               \n";
                xWon = true;
            }
            if(areaN1.equals("X") && areaN2.equals("X") && areaN3.equals("X")) {
                xWonLine = "                               \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                xWon = true;
            }
            if(areaN4.equals("X") && areaN5.equals("X") && areaN6.equals("X")) {
                xWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                xWon = true;
            }
            if(areaN7.equals("X") && areaN8.equals("X") && areaN9.equals("X")) {
                xWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n                               \n";
                xWon = true;
            }
            if(areaN1.equals("X") && areaN5.equals("X") && areaN9.equals("X")) {
                xWonLine = "                               \n  "+"╲"+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"╲"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+"╲"+"  \n                               \n";
                xWon = true;
            }
            if(areaN7.equals("X") && areaN5.equals("X") && areaN3.equals("X")) {
                xWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+"╱"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"╱"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"╱"+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                xWon = true;
            }

            if(areaN1.equals("\uD801\uDCC2") && areaN4.equals("\uD801\uDCC2") && areaN7.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+"┃"+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+"┃"+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"┃"+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                oWon = true;
            }
            if(areaN2.equals("\uD801\uDCC2") && areaN5.equals("\uD801\uDCC2") && areaN8.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+areaN1+" ┃ "+"┃"+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"┃"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+"┃"+" ┃ "+areaN9+"  \n                               \n";
                oWon = true;
            }
            if(areaN3.equals("\uD801\uDCC2") && areaN6.equals("\uD801\uDCC2") && areaN9.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+"┃"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+"┃"+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+"┃"+"  \n                               \n";
                oWon = true;
            }
            if(areaN1.equals("\uD801\uDCC2") && areaN2.equals("\uD801\uDCC2") && areaN3.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                oWon = true;
            }
            if(areaN4.equals("\uD801\uDCC2") && areaN5.equals("\uD801\uDCC2") && areaN6.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                oWon = true;
            }
            if(areaN7.equals("\uD801\uDCC2") && areaN8.equals("\uD801\uDCC2") && areaN9.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"━━━"+"┃"+"━━━"+"┃"+"━━━"+"  \n                               \n";
                oWon = true;
            }
            if(areaN1.equals("\uD801\uDCC2") && areaN5.equals("\uD801\uDCC2") && areaN9.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+"╲"+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"╲"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+areaN7+" ┃ "+areaN8+" ┃ "+"╲"+"  \n                               \n";
                oWon = true;
            }
            if(areaN7.equals("\uD801\uDCC2") && areaN5.equals("\uD801\uDCC2") && areaN3.equals("\uD801\uDCC2")) {
                oWonLine = "                               \n  "+areaN1+" ┃ "+areaN2+" ┃ "+"╱"+"  \n ━━━+━━━+━━━ \n  "+areaN4+" ┃ "+"╱"+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"╱"+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n";
                oWon = true;
            }

        }
    }
}
