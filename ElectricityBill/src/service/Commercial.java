package service;

import entity.Connection;

public class Commercial extends Connection {
    public  Commercial(int consumerNo, String consumerName, int unitsConsumed){
        super(consumerNo, consumerName, unitsConsumed);
    }

    @Override
    public double calculateBillAmt(){
        double bill=0;
        int units=unitsConsumed;
        if (units <= 50) {
            bill = units * 5.2;
        } else if (units <= 100) {
            bill = (50 * 5.2) + (units - 50) * 6.8;
        } else {
            bill = (50 * 5.2) + (50 * 6.8) + (units - 100) * 8.3;
        }
        return bill;
    }
}
