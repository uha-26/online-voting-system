import java.util.Scanner;

class voter{
    int voterid;
    String name;
    boolean isvoted;

    public voter(int voterid,String name){
        this.voterid=voterid;
        this.name=name;
        this.isvoted=false;
    }
}

class candidate{
    int candidateid;
    String name;
    int votes;

    public candidate(int candidateid,String name){
        this.candidateid=candidateid;
        this.name=name;
        this.votes=0;
    }
}
    public class onlinevotingsystem {
        //main method
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            voter[] voters=new voter[10];
            candidate[] candidates=new candidate[5];
            int votercount =0;

            //predefined candidates
            candidates[0]=new candidate(1,"alice");
            candidates[1]=new candidate(2,"Bob");
            candidates[2]=new candidate(3,"Mike");
            int choice;
            do{
                System.out.println("X:\n==== online voting system ====");
                System.out.println("x:1.register voter.");
                System.out.println("x:2.view candidates.");
                System.out.println("x:3.cast vote");
                System.out.println("x:4.view results.");
                System.out.println("x:5.exit.");
                System.out.print("s:enter your choice:");

                choice=sc.nextInt();

                switch (choice){
                    case 1:
                        System.out.print("s:enter voter id:");
                        int id =sc.nextInt();
                        sc.nextLine();
                        System.out.print("s:enter name");
                        String name =sc.nextLine();
                        voters[votercount++]=new voter(id,name);
                        System.out.println("x:voter register successfully!");
                        break;
                    case 2:
                        System.out.println("x:\n---candidate list---");
                        for(int i=0;i<3;i++)
                        {
                             System.out.println(
                                "Candidate ID: " + candidates[i].candidateid +
                                " | Name: " + candidates[i].name);
                        }
                        break;

                    case 3:
                        System.out.print("s:enter voter id:");
                        int vid =sc.nextInt();
                        voter currentvoter = null;
                        for(int i=0;i<3;i++){
                            if(voters[i].voterid == vid){
                                currentvoter = voters[i];
                                break;
                                
                            }
                         }
                            if(currentvoter ==null)
                            {
                               System.out.println("x:voter not found!");
                               break;

                            }
                            if (currentvoter.isvoted){
                            System.out.println("x:you have already voted!");
                            break;
                            }
                            System.out.println("x:choose candidate:");
                            for(int i=0;i<3;i++){
                                 System.out.println(
                                "Candidate ID: " + candidates[i].candidateid +
                                " | Name: " + candidates[i].name);
                            }
                            int cid =sc.nextInt();
                            for(int i=0;i<3;i++){
                                if(candidates[i].candidateid == cid){
                                    candidates[i].votes++;
                                    currentvoter.isvoted=true;
                                    System.out.println("x:voted casted succcessfully!");
                                    break; 
                                     }
                                    }  
                                     break;
                                case 4:
                                     System.out.println("x:\n---voting results--");
                                     for(int i=0;i<3;i++){
                                      System.out.println(
                                    "Candidate Name: " + candidates[i].name +
                                    " | Votes: " + candidates[i].votes);
                                }
                                     break;
                                case 5:  
                                    System.out.println("x:thankyou for using online voting system");
                                     break;
                                default:
                                    System.out.println("x:Invalid choice!");
                                

                }



            }while(choice != 5);
            sc.close();
        }
    
}
