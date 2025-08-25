import entity.Connection;
import exception.InvalidConnectionException;
import exception.InvalidReadingException;
import service.Commercial;
import service.Domestic;

import java.util.Scanner;

public class EBMain {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        try{
            System.out.print("Enter Consumer Number: ");
            int consumerNo=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Consumer Name: ");
            String consumerName=sc.nextLine();

            System.out.print("Enter Connection Type (Domestic/Commercial): ");
            String connectionType=sc.nextLine();

            System.out.print("Enter Units Consumed: ");
            int unitConsumed=sc.nextInt();

            Connection connection;

            if(connectionType.equalsIgnoreCase("Domestic")){
                connection=new Domestic(consumerNo,consumerName,unitConsumed);
            }
            else if(connectionType.equalsIgnoreCase("Commercial")){
                connection=new Commercial(consumerNo, consumerName, unitConsumed);
            }
            else{
                throw new InvalidConnectionException("Invalid connection type entered!");
            }

            double bill=connection.generateBill(connectionType);
            System.out.println("\n-----Electricity Bill-----");
            System.out.println("Consumer No     : "+consumerNo);
            System.out.println("Consumer Name   : "+consumerName);
            System.out.println("Connection      : "+connectionType);
            System.out.println("Final Bill      : "+bill);
        }
        catch (InvalidReadingException | InvalidConnectionException e){
            System.out.println("Error : "+ e.getMessage());
        }
        catch (Exception e){
            System.out.println("Unexpected Error : "+e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}
