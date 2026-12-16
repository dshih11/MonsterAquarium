import java.awt.*;

public class Gorilla {
    //VARIABLE DECLARATION SECTION
    //Here's where you state which variables you are going to use.
    public String name;                //holds the name of the hero
    public int xpos;                //the x position
    public int ypos;                //the y position
    public int dx;                    //the speed of the hero in the x direction
    public int dy;                    //the speed of the hero in the y direction
    public int width;
    public int height;
    public boolean isAlive;//a boolean to denote if the hero is alive or dead.
    public Rectangle hitBox;
    public boolean isCrashing;

    // METHOD DEFINITION SECTION

    // Constructor Definition
    // A constructor builds the object when called and sets variable values.


    //This is a SECOND constructor that takes 3 parameters.  This allows us to specify the hero's name and position when we build it.
    // if you put in a String, an int and an int the program will use this constructor instead of the one above.
    public Gorilla (int pXpos, int pYpos) {
        xpos = pXpos;
        ypos = pYpos;
        dx =((int)(Math.random() *11));
        dy =((int)(Math.random() *12));
        width = 60;
        height = 60;
        isAlive = true;
        hitBox = new Rectangle(xpos, ypos, width, height);
        isCrashing = false;

    } // constructor

    //The move method.  Everytime this is run (or "called") the hero's x position and y position change by dx and dy
    public void move() {
        wrap();
        xpos = xpos + dx;
        ypos = ypos + dy;
        hitBox = new Rectangle(xpos, ypos, width, height);
    }
    public void wrap() {
        System.out.println(ypos);
        if(ypos > 700) {//bottom wall
            ypos = 0;
        }
        //todo: make the asteroids wrap on all walls
        if(xpos > 1000) {
            xpos = 0;
        }
        if(ypos < 0) {//bottom wall
            ypos = 700;
        }
        if(xpos < 0) {
            xpos = 1000;
        }
    }
}
