package Mestre.entities;

public class ImportedProduct extends product {

    private Double customsFee;

    public ImportedProduct( String name, Double price, Double customsFee) {
        super(name, price);
        this.customsFee = customsFee;
    }

    public Double totalPrice(){
        return customsFee;
    }

}
