public class Owins {
    public void Boolean(boolean oWon, String oWonLine, String areaN1, String areaN2, String areaN3, String areaN4, String areaN5, String areaN6, String areaN7, String areaN8, String areaN9) {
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