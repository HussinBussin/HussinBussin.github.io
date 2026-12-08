/**
 * Discription: This program will make A party trivia game that can be played by up to 4 players the first player clicks start and it rolls a random number between
 * 1-6 each number has its own value lets say 1 is sports 2 is popculture 3 is movies and tv so on and so forth then it rolls a random number between 1-10 to get
 * a question meaning every sub section will have 10 questions each if they get an answer correct they get a point and the points get displayed and when a person
 * gets 10 points the game will end

 *
 * @author (Hussein Ahmed)
 * @version (5/29/2026)
 */
import java.util.Scanner;
public class AhmedSummitiveTriviaGame
{
    public static void main(String[] args)
    {
        //declaring array of type string to store player names
        String[] arrPlayers;
        //declareing array of type byte to store pints
        byte[] arrPoints;
        //declareing variable of type byte to store #of players
        byte bytNumOfPlayers = 0;
        //declareing variables of type boolean to store correct answers & for errortraping
        boolean bolAnswer = false;
        boolean bolError = false;
        //creating start screen  and asking for #of players
        //loop a try catch block to avoid runtime error
        do
        {
            try
            {
                //prompt the user for the # of players and set the variables
                threePause();
                //clearing terminal window
                clear();
               
                System.out.println("WELCOME TO TRIVIA KINGDOM");
                System.out.println("How meny players are playing?(Min 2, Max 2)");
                bytNumOfPlayers = new Scanner(System.in).nextByte();
                //updating boolean to stop looping
                bolError = false;
                //check if the number is not 2 thru 4
                if(bytNumOfPlayers <2)
                {
                    //clearing terminal window
                    clear();
                    //output error message
                    System.out.println("ERROR PLS ENTER INTIGER MORE THAN 1 AND LESS THAN 3");
                    //updating boolean to continue looping
                    bolError = true;
                   
                }
                else if(bytNumOfPlayers >2)
                {
                    //clearing terminal window
                    clear();
                    //output error message
                    System.out.println("ERROR PLS ENTER INTIGER MORE THAN 1 AND LESS THAN 3");
                    //updating boolean to continue looping
                    bolError = true;
                   
                }
            }
            catch(Exception e)
            {
                //clearing terminal window            
                clear();
                //output error message
                System.out.println("ERROR WRONG INPUT");
                //updating boolean to continue looping
                bolError = true;
                   
            }
        }while(bolError);
        //innitializing the arrays
        arrPlayers = new String[bytNumOfPlayers];
        arrPoints = new byte[bytNumOfPlayers];
        // creating for loop to set player names
        for (byte bytIndex = 0; bytIndex <arrPlayers.length; bytIndex++)
        {
           
            System.out.println("What is the name of player #"+(bytIndex+1));
            arrPlayers[bytIndex] = new Scanner(System.in).nextLine();
        }
        clear();
        //rolling for catigory
        for(byte bytIndex = 0; bytIndex <4; bytIndex++ )
        {
            do
            {
                clear();
               
               
                if ( bytIndex % 2 == 0)
                {
                    System.out.println(arrPlayers[0] + " is rolling for a catigory");
                    arrPoints[0] += catigorysRoll();
                    System.out.println(arrPlayers[0] + "has " + arrPoints[0] + " Points");
                    System.out.println(arrPlayers[1] + "has " + arrPoints[1] + " Points");
                }
                else
                {
                   System.out.println(arrPlayers[1] + " is rolling for a catigory");
                   arrPoints[1] += catigorysRoll();
                   System.out.println(arrPlayers[0] + "has " + arrPoints[0] + " Points");
                    System.out.println(arrPlayers[1] + "has " + arrPoints[1] + " Points");
                }
               
               
            }while(arrPoints[bytIndex]<10);
           
        }
        if(bytNumOfPlayers == 2)
        {
            if(arrPoints[0] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[0]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[1] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[1]+ " YOU ARE THE WINNER!!!");
            }
        }
        else if(bytNumOfPlayers == 3)
        {
            if(arrPoints[0] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[0]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[1] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[1]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[2] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[2]+ " YOU ARE THE WINNER!!!");
            }
        }
        else if (bytNumOfPlayers == 4)
        {
            if(arrPoints[0] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[0]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[1] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[1]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[2] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[2]+ " YOU ARE THE WINNER!!!");
            }
            else if(arrPoints[3] == 10)
            {
                System.out.println("CONGRATS " +arrPlayers[3]+ " YOU ARE THE WINNER!!!");
            }
        }
    }
   
   
   
   
    //creating a mathod for rolling a catigory
    public static byte catigorysRoll()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        // outputing player turn
       
       
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*5 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            System.out.println("the catigory that was selected was Sports");
            return sports();
        }
        else if (bytRandomNum == 2)
        {
            System.out.println("the catigory that was selected was Famous People");
            return famousPeople();
        }
        else if (bytRandomNum == 3)
        {
            System.out.println("the catigory that was selected was Common Knowledge");
            return commonKnowledge();
        }
        else if (bytRandomNum == 4)
        {
            System.out.println("the catigory that was selected was Movies & Tv");
            return moviesTv();
        }
        else if (bytRandomNum == 5)
        {
            System.out.println("the catigory that was selected was Video Games");
            return videoGames();
        }
        else
        {
            System.out.println("the catigory that was selected was Food");
            return Food();
        }
       
    }
    //creating a method to collect the answer and returning the point
    public static byte question(char chrAnswer )
    {
        //setting veriables for user responce using char and making another of type boolean for the error trapsng
        char chrUserResponce = ' ';
        boolean bolError = true;
        //making the looped try catch
        do
        {
            try
            {
                chrUserResponce = new Scanner(System.in).next().toUpperCase().charAt(0);
                if(chrUserResponce == 'A' || chrUserResponce == 'B' || chrUserResponce == 'C' || chrUserResponce == 'D')
                {    
                    if(chrAnswer == chrUserResponce)
                    {
                        System.out.println("CORRECT +1 POINT");
                        bolError = false;
                        threePause();
                        clear();
                        return 1;
                    }
                    else
                    {
                        System.out.println("INCORRECT +0 POINTS");
                        bolError = false;
                        threePause();
                        clear();
                        return 0;
                       
                       
                    }
                   
                }
                else
                {
                    System.out.println("ERROR PLEASE ENTER A LETTER A B C OR D");
                    bolError = true;
                }
            }
            catch(Exception e)
            {
                System.out.println("ERROR PLEASE ENTER A LETTER A B C OR D");
                bolError = true;
            }
        }while(bolError);
        threePause();
        clear();
        return 0;
       
    }
   
    //creating 6 methodes to hold the catigory questions
    public static byte sports()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'A';
        char chrAns2 = 'C';
        char chrAns3 = 'D';
        char chrAns4 = 'B';
        char chrAns5 = 'A';
        char chrAns6 = 'A';
        char chrAns7 = 'B';
        char chrAns8 = 'C';
        char chrAns9 = 'D';
        char chrAns0 = 'D';
       
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            //question
            System.out.println("Who won the FIFA world cup 2022");
            System.out.println("A) Argentina");
            System.out.println("B) France");
            System.out.println("C) Portugal");
            System.out.println("D) Morroco");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("Who is has the title the egyptian king");
            System.out.println("A) Ronaldo");
            System.out.println("B) Messi");
            System.out.println("C) Mohammed Salah");
            System.out.println("D) Michel Jackson");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("What Premire league Team has never won the champions league");
            System.out.println("A) Manchester United");
            System.out.println("B) Manchester City");
            System.out.println("C) Liverpool");
            System.out.println("D) Arsenal");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("What is the largest sports event?");
            System.out.println("A) Superbowl");
            System.out.println("B) Fifa World Cup");
            System.out.println("C) The Olympics");
            System.out.println("D) Champions league");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("Who won the world cup 2018");
            System.out.println("A) France)");
            System.out.println("B) Argentina");
            System.out.println("C) EGYPT");
            System.out.println("D) Brazil");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("What’s the diameter of a basketball hoop in inches?");
            System.out.println("A) 18 inches");
            System.out.println("B) 16 inches");
            System.out.println("C) 20 inches");
            System.out.println("D) 14 inches");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("How often is the olympics held");
            System.out.println("A) every year");
            System.out.println("B) every 3 years");
            System.out.println("C) every 4 years");
            System.out.println("D) every 2 years");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("What sport is best known as the “king of sports”");
            System.out.println("A) basketball");
            System.out.println("B) American Football");
            System.out.println("C) Hockey");
            System.out.println("D) Soccer");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("What are the two national sports of Canada?");
            System.out.println("A) soccer and basket ball");
            System.out.println("B) football and hockey");
            System.out.println("C) track and feild");
            System.out.println("D) hockey and Lacrosse ");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("Where will the 2028 Summer Olympics be held?");
            System.out.println("A) Las Vages");
            System.out.println("B) New York");
            System.out.println("C) Kanata");
            System.out.println("D) Las Angilas");
            return question(chrAns0);
        }
    }
    public static byte famousPeople()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'A';
        char chrAns2 = 'B';
        char chrAns3 = 'C';
        char chrAns4 = 'D';
        char chrAns5 = 'A';
        char chrAns6 = 'B';
        char chrAns7 = 'C';
        char chrAns8 = 'D';
        char chrAns9 = 'D';
        char chrAns0 = 'A';
       
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            //question
            System.out.println("What are Lady Gaga fans known as?");
            System.out.println("A) Little Monsters");
            System.out.println("B) Gaga-iens");
            System.out.println("C) Gaga-sapeins");
            System.out.println("D) Big Monsters");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("What is Meghan Markle's real first name");
            System.out.println("A) Meghan");
            System.out.println("B) Rachel");
            System.out.println("C) Valerie");
            System.out.println("D) Machelle");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("Who performed at the 2023 Super Bowl Halftime Show?");
            System.out.println("A) Bad Bunny");
            System.out.println("B) Kendrick Lamar");
            System.out.println("C) Rihanna");
            System.out.println("D) Abd Elrahman Atia (The GOAT)");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("As of 2025, who has the most Instagram followers?");
            System.out.println("A) Hamza Alsweati (@h.m.zp)");
            System.out.println("B) Mr Beast");
            System.out.println("C) Messi");
            System.out.println("D) Christiano Ronaldo");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("Who is the only Kardashian without kids?");
            System.out.println("A) Kendal");
            System.out.println("B) Kylie");
            System.out.println("C) Khloé");
            System.out.println("D) Robert");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("Jennifer Lopez’s 2000 Grammy Awards look led to the invention of what?");
            System.out.println("A) Microsoft");
            System.out.println("B) Google");
            System.out.println("C) Minecraft");
            System.out.println("D) Max o'Didily");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("Which celebrity has never had a residency in Las Vegas?");
            System.out.println("A) Shania Twain");
            System.out.println("B) Bruno Mars");
            System.out.println("C) Doja Cat");
            System.out.println("D) Rod Stewart");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("What was the name of Prince William and Princess Kate's first baby?");
            System.out.println("A) Geoff");
            System.out.println("B) Nash");
            System.out.println("C) Jeff");
            System.out.println("D) George");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("All of these celebrities are Canadian except?");
            System.out.println("A) Sandra Oh");
            System.out.println("B) Drake");
            System.out.println("C) Michael Bublé");
            System.out.println("D) Ciara");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("Aside from 2023, when was the last year both SAG-AFTRA and the WGA struck");
            System.out.println("A) 1960");
            System.out.println("B) 1970");
            System.out.println("C) 1980");
            System.out.println("D) 1990");
            return question(chrAns0);
        }
    }
     public static byte commonKnowledge()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'C';
        char chrAns2 = 'B';
        char chrAns3 = 'D';
        char chrAns4 = 'C';
        char chrAns5 = 'B';
        char chrAns6 = 'D';
        char chrAns7 = 'B';
        char chrAns8 = 'B';
        char chrAns9 = 'B';
        char chrAns0 = 'C';
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
      if (bytRandomNum == 1)
        {
            //question
            System.out.println("What is the hardest natural material on Earth?");
            System.out.println("A) Quartz");
            System.out.println("B) Iron");
            System.out.println("C) Topaz");
            System.out.println("D) Diamond");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("Which planet in our solar system is closest to the Sun?");
            System.out.println("A) Venus");
            System.out.println("B) Mercury");
            System.out.println("C) Mars");
            System.out.println("D) Earth");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("Who painted the Mona Lisa?");
            System.out.println("A) Vincent van Gogh");
            System.out.println("B) Claude Monet");
            System.out.println("C) Pablo Picasso");
            System.out.println("D) Leonardo da Vinci");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("What is the capital city of Spain?");
            System.out.println("A) Barcelona");
            System.out.println("B) Lisbon");
            System.out.println("C) Madrid");
            System.out.println("D) Rome");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("How many keys are on a standard classic piano?");
            System.out.println("A) 76");
            System.out.println("B) 88");
            System.out.println("C) 92");
            System.out.println("D) 67");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("What is the largest ocean on Earth?");
            System.out.println("A) Atlantic Ocean");
            System.out.println("B) Indian Ocean");
            System.out.println("C) Arctic Ocean");
            System.out.println("D) Pacific Ocean");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("Which gas do plants absorb from the atmosphere?");
            System.out.println("A) O");
            System.out.println("B) CO2");
            System.out.println("C) N");
            System.out.println("D) H");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("In what year did the RMS Titanic sink in the Atlantic Ocean?");
            System.out.println("A) 1905");
            System.out.println("B) 1912");
            System.out.println("C) 1923");
            System.out.println("D) 1898");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("What is the primary ingredient in traditional guacamole?");
            System.out.println("A) Tomato");
            System.out.println("B) Avacado");
            System.out.println("C) Peas");
            System.out.println("D) Sour Cream");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("What is the most populous country in the world (as of 2026)");
            System.out.println("A) US of A");
            System.out.println("B) China");
            System.out.println("C) India");
            System.out.println("D) Indonesia");
            return question(chrAns0);
        }
    }
    public static byte moviesTv()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'A';
        char chrAns2 = 'C';
        char chrAns3 = 'A';
        char chrAns4 = 'C';
        char chrAns5 = 'D';
        char chrAns6 = 'B';
        char chrAns7 = 'B';
        char chrAns8 = 'C';
        char chrAns9 = 'B';
        char chrAns0 = 'D';
       
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            //question
            System.out.println("In the 1994 classic Forrest Gump, which famous phrase is often used to describe life?");
            System.out.println("A) Life is like a box of chocolates");
            System.out.println("B) There's no place like home.");
            System.out.println("C) Houston, we have a problem.");
            System.out.println("D) You can't handle the truth!");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("In the Marvel Cinematic Universe, what is the name of Thor's magical hammer?");
            System.out.println("A) Excalibur");
            System.out.println("B) Stormbreaker");
            System.out.println("C) Mjolnir");
            System.out.println("D) Gungnir");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("In the hit TV show Friends, what was the name of Ross Geller's pet monkey?");
            System.out.println("A) Marcel");
            System.out.println("B) Caesar");
            System.out.println("C) Abu");
            System.out.println("D) Bingo");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("What is the name of the fictional African country that Black Panther protects?");
            System.out.println("A) Zamunda");
            System.out.println("B) Genovia");
            System.out.println("C) Wakanda");
            System.out.println("D) Madripoor");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("Which Alfred Hitchcock thriller is notorious for its shocking, iconic shower scene?");
            System.out.println("A) Vertigo");
            System.out.println("B) Rear Window");
            System.out.println("C) The Birds");
            System.out.println("D) Psycho");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("What is the name of the yellow, animated sponge who lives in a pineapple under the sea?");
            System.out.println("A) Patrick");
            System.out.println("B) SpongeBob SquarePants");
            System.out.println("C) Squidward");
            System.out.println("D) Gary");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("In The Matrix, what color is the pill that Neo takes to see the truth about the world?");
            System.out.println("A) Blue");
            System.out.println("B) Red");
            System.out.println("C) Green");
            System.out.println("D) Yellow");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("Which legendary actor has played the character of James Bond the most times in the official film franchise?");
            System.out.println("A) Sean Connery");
            System.out.println("B) Pierce Brosnan");
            System.out.println("C) Roger Moore");
            System.out.println("D) Daniel Craig");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("In the classic TV series The Office, what paper company do the characters work for?");
            System.out.println("A) Initech");
            System.out.println("B) Dunder Mifflin");
            System.out.println("C) Sterling Cooper");
            System.out.println("D) Massive Dynamic");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("What is the highest-grossing film of all time worldwide (not adjusted for inflation)?");
            System.out.println("A) Avengers: Endgame");
            System.out.println("B) Star Wars: The Force Awakens");
            System.out.println("C) Titanic");
            System.out.println("D) Avatar");
            return question(chrAns0);
        }
    }
    public static byte videoGames()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'B';
        char chrAns2 = 'B';
        char chrAns3 = 'C';
        char chrAns4 = 'C';
        char chrAns5 = 'D';
        char chrAns6 = 'D';
        char chrAns7 = 'A';
        char chrAns8 = 'C';
        char chrAns9 = 'D';
        char chrAns0 = 'D';
        char chrUserResponce = ' ';
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            //question
            System.out.println("What is the name of the princess that Mario typically rescues?");
            System.out.println("A) Seamus");
            System.out.println("B) Peach");
            System.out.println("C) Daisy");
            System.out.println("D) Rosalina");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("In what year was the original Pac-Man arcade game released?");
            System.out.println("A) 1978");
            System.out.println("B) 1980");
            System.out.println("C) 1982");
            System.out.println("D) 1984");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("Which video game studio developed The Witcher and Cyberpunk 2077?");
            System.out.println("A) Bethesda Game Studios");
            System.out.println("B) BioWare");
            System.out.println("C) CD Projekt Red");
            System.out.println("D) Rockstar Games");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("What is the best-selling video game of all time as of 2026?");
            System.out.println("A) GTA VI");
            System.out.println("B) Tetris");
            System.out.println("C) Minecraft");
            System.out.println("D) Super Mario Bros");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("Which of these Pokémon is the iconic mascot of the franchise");
            System.out.println("A) Charizard");
            System.out.println("B) Jigglypuff");
            System.out.println("C) Bulbasaur");
            System.out.println("D) Pikachu");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("Who composed the legendary, iconic soundtrack for the original Doom (1993)?");
            System.out.println("A) Koji Kondo");
            System.out.println("B) Mick Gordon");
            System.out.println("C) Nobuo Uematsu");
            System.out.println("D) Bobby Prince");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("What is the name of the fictional world where The Legend of Zelda: Ocarina of Time takes place?");
            System.out.println("A) Hyrule");
            System.out.println("B) Tamriel");
            System.out.println("C) The Lands Between");
            System.out.println("D) Albion");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("What is the name of the protagonist in the Halo series?");
            System.out.println("A) Commander Shepard");
            System.out.println("B) Gordon Freeman");
            System.out.println("C) Master Chief");
            System.out.println("D) Marcus Fenix");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("Which console was the first to use optical discs (CDs) as its primary storage medium?");
            System.out.println("A) PlayStation");
            System.out.println("B) Sega Saturn");
            System.out.println("C) 3DO Interactive Multiplayer");
            System.out.println("D) TurboGrafx-CD");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("In Minecraft, what is the name of the hostile, exploding green mob?");
            System.out.println("A) Zombie");
            System.out.println("B) Skeleton");
            System.out.println("C) Enderman");
            System.out.println("D) Creeper");
            return question(chrAns0);
        }
    }
    public static byte Food()
    {
        //declaring variable to store the random num
        byte bytRandomNum;
        //declairing 10 varriables of type char to stor correct answers
        char chrAns1 = 'C';
        char chrAns2 = 'B';
        char chrAns3 = 'C';
        char chrAns4 = 'B';
        char chrAns5 = 'A';
        char chrAns6 = 'D';
        char chrAns7 = 'B';
        char chrAns8 = 'B';
        char chrAns9 = 'C';
        char chrAns0 = 'C';
       
        //getting the randome num
        bytRandomNum = (byte)(Math.round(Math.random()*9 + 1));
        //setting values to each number
       
        if (bytRandomNum == 1)
        {
            //question
            System.out.println("Which of these popular baking ingredients technically never spoils?");
            System.out.println("A) Sugar");
            System.out.println("B) Salt");
            System.out.println("C) Honey");
            System.out.println("D) Flour");
            return question(chrAns1);
        }
        else if (bytRandomNum == 2)
        {
            //question
            System.out.println("What leafy salad green is actually a member of the sunflower family?");
            System.out.println("A) Spinach");
            System.out.println("B) Lettuce");
            System.out.println("C) Arugula");
            System.out.println("D) Kale");
            return question(chrAns2);
        }
        else if (bytRandomNum == 3)
        {
            //question
            System.out.println("Which country gets historical credit for inventing French fries?");
            System.out.println("A) France");
            System.out.println("B) United States");
            System.out.println("C) Belgium");
            System.out.println("D) Canada");
            return question(chrAns3);
        }
        else if (bytRandomNum == 4)
        {
            //question
            System.out.println("What is the only fruit that has its seeds on the outside?");
            System.out.println("A) Apple");
            System.out.println("B) Strawberry");
            System.out.println("C) Kiwi");
            System.out.println("D) Pineapple");
            return question(chrAns4);
        }
        else if (bytRandomNum == 5)
        {
            //question
            System.out.println("What is the most widely-eaten food staple worldwide?");
            System.out.println("A) Rice");
            System.out.println("B) Bread");
            System.out.println("C) Potatoes");
            System.out.println("D) Corn");
            return question(chrAns5);
        }
        else if (bytRandomNum == 6)
        {
            //question
            System.out.println("Which nut is the traditional base ingredient used to make marzipan?");
            System.out.println("A) Walnut");
            System.out.println("B) Pistachio");
            System.out.println("C) Peanut");
            System.out.println("D) Almond");
            return question(chrAns6);
        }
        else if (bytRandomNum == 7)
        {
            //question
            System.out.println("Which spice is known to be the most expensive in the world by weight?");
            System.out.println("A) Black Pepper");
            System.out.println("B) Saffron");
            System.out.println("C) Cumin");
            System.out.println("D) Cardamom");
            return question(chrAns7);
        }
        else if (bytRandomNum == 8)
        {
            //question
            System.out.println("Mozzarella cheese is traditionally made using the milk of what animal?");
            System.out.println("A) Cow");
            System.out.println("B) Water Buffalo");
            System.out.println("C) Goat");
            System.out.println("D) Sheep");
            return question(chrAns8);
        }
        else if (bytRandomNum == 9)
        {
            //question
            System.out.println("What is the main ingredient in the Middle Eastern dish falafel?");
            System.out.println("A) Lentils");
            System.out.println("B) Feta cheese");
            System.out.println("C) Chickpeas");
            System.out.println("D) Eggplant");
            return question(chrAns9);
        }
        else
        {
            //question
            System.out.println("What fast-food chain was the first to offer a vegetarian burger?");
            System.out.println("A) McDonald's");
            System.out.println("B) Wendy's");
            System.out.println("C) Burger King");
            System.out.println("D) Subway");
            return question(chrAns0);
        }
    }
   
   
    //creating method for 3 second pause
    public static void threePause()
    {
        try {
            // Pauses execution for 3 seconds (3000 milliseconds)
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            // Restore interrupted status
            Thread.currentThread().interrupt();
        }
    }
   
    //creating method for clearing terminal window
    public static void clear()
    {
        //clearing terminal window            
        System.out.println('\u000C');
    }
}