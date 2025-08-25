package entity;

import exception.InvalidReadingException;
import exception.InvalidConnectionException;
public abstract class Connection {
    protected int consumerNo;
    protected String consumerName;
    protected int unitsConsumed;

    public Connection(int consumerNo, String consumerName, int unitsConsumed){
        this.consumerNo = consumerNo;
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    public abstract double calculateBillAmt();

    public void validate(String connectionType) throws InvalidConnectionException, InvalidReadingException {
        if(unitsConsumed < 0){
            throw new InvalidReadingException("Invalid Reading: Units cannot be negative");
        }

        if(!connectionType.equalsIgnoreCase("Domestic") &&
                !connectionType.equalsIgnoreCase("Commercial")){
            throw new InvalidConnectionException("Invalid Connection Type");
        }
    }

    public double generateBill(String connectionType) throws InvalidReadingException, InvalidConnectionException {
        validate(connectionType);

        double billAmount = calculateBillAmt();
        if(billAmount > 10000){
            double duty = billAmount * 0.09;
            billAmount += duty;
        }
        return billAmount;
    }
}