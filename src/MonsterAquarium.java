//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class MonsterAquarium implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image dinoPic;
	public Image fishPic;
	public Image manPic;
	public Image monkeyPic;
	public Image backgroundPic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	private Dinosaur dino;
	private Shark fish;
	private Cowboy man;
	private Gorilla monkey;


   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		MonsterAquarium ex = new MonsterAquarium();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public MonsterAquarium() {
      
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		dinoPic = Toolkit.getDefaultToolkit().getImage("dinosaur.png"); //load the picture
		dino = new Dinosaur(10,100);
		manPic = Toolkit.getDefaultToolkit().getImage("cowboy.png");//load the picture
		man = new Cowboy (70,100);
		monkeyPic = Toolkit.getDefaultToolkit().getImage("gorilla.png");//load the picture
		monkey = new Gorilla (70,100);
		backgroundPic = Toolkit.getDefaultToolkit().getImage("jungle.jpg");//load the picture

	}// MonsterAquarium()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects
		crashing();
		dino.move();
		man.move();
		monkey.move();
	}
	
   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);
		g.drawImage(backgroundPic, 0,0, WIDTH, HEIGHT, null);

      //draw the image of the astronaut
		g.drawImage(dinoPic, dino.xpos, dino.ypos, dino.width, dino.height, null);
		g.drawImage(manPic, man.xpos, man.ypos, man.width, man.height, null);
		g.drawImage(monkeyPic, monkey.xpos, monkey.ypos, monkey.width, monkey.height, null);

		g.dispose();

		bufferStrategy.show();
	}
	public void crashing (){
		if(dino.hitBox.intersects(man.hitBox) && dino.isCrashing == false){//when they are intersecting
			System.out.println("crash");
			dino.dx = -dino.dx;
			man.dx = -man.dx;
			dino.height = 4+dino.height;
			dino.width = 4+dino.width;
			man.height = 4+man.height;
			man.width = 4+man.width;


			dino.isCrashing = true;
		}

		if(!dino.hitBox.intersects(man.hitBox)){//when they are not intersecting
			dino.isCrashing = false;
		}
		if(monkey.hitBox.intersects(man.hitBox) && monkey.isCrashing == false);//finish this if statement to make gorilla and cowboy crash

	}
}