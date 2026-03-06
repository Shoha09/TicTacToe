public class Xwins {
    public boolean Boolean(boolean xWon, String xWonLine, String areaN1, String areaN2, String areaN3, String areaN4, String areaN5, String areaN6, String areaN7, String areaN8, String areaN9) {
        //                               \n  "+"areaN1"+" ┃ "+areaN2+" ┃ "+areaN3+"  \n ━━━+━━━+━━━ \n  "+"areaN4"+" ┃ "+areaN5+" ┃ "+areaN6+"  \n ━━━+━━━+━━━ \n  "+"areaN7"+" ┃ "+areaN8+" ┃ "+areaN9+"  \n                               \n"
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
        return xWon;
    }
}
