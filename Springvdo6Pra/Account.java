package src;
import java.util.List;


public class Account {
    private int accno;
    private String acctype;
    private double bal;

    public Account(){

    }

    public Account(int accno, String acctype, double bal){
        this.accno=accno;
        this.acctype=acctype;
        this.bal=bal;
    }

    @Override
    public String toString(){
        return "Account [accno.= ]"+ accno + " acctype= "+ acctype + "balance= " + bal +"]";
    }

}

