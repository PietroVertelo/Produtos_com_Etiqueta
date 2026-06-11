package Mestre.entities;

import java.util.Date;

public class UsedProduct extends product{

    private Date manufactureDate;

    public UsedProduct( String name, Double price, Date manufactureDate) {
        super(name, price);
        this.manufactureDate = manufactureDate;
    }

    public Date data(){
        return data();
    }
}
