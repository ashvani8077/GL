package service;

import entity.Connection;
public class Domestic extends Connection {
    public Domestic(int consumerNo, String consumerName, int unitsConsumed){
        super(consumerNo,consumerName,unitsConsumed);
    }

    @Override
    public double calculateBillAmt(){
        double bill=0;
        int units=unitsConsumed;
        if(units<=50){
            bill=units*2.3;
        }
        else if(units<=100){
            bill=(50*2.3)+(units-50)*4.2;
        }
        else{
            bill=(50 * 2.3) + (50 * 4.2) + (units - 100) * 5.5;
        }
        return  bill;
    }
}
