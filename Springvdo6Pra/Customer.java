import java.util.List;
import java.util.Map;
import java.util.set;
import java.util.Properties;


public class Customer{
    private int cid;
    private String cname;
    private String email;
    private long phone;


    public Customer(int cid, String cname, String email, long phone){
        super();
        this.cid=cid;
        this.cname=cname;
        this.email=email;
        this.phone=phone;
    }

    private List<String> emails;
    private Set<Integer> phones;
    private Map<String, Integer> refs;
    private Properties myprops;
    private Address address;
    private List<Account> accounts;

    public  int getcid(){
        return cid;        
    }

    public void setcid(int cid){
        this.cid=cid;
    }

    public String getcname(){
        return cname;
    }

    public void setcname(String cname){
        this.cname=cname;
    }

    public String getemail(){
        return email;
    }

    public void setemail(String email){
        this.email=email;
    }

    public String getphone(){
        return phone;
    }

    public void setphone(long phone){
        this.phone=phone;
    }

    public List<String> getEmails(){
        return emails;
    }

    public void setemails(List<String> emails){
        this.emails= emails;
         
    }

    public Set<Integer> getphones(){
        return phones;
    }

    public void setphones(Set<Integer>){
        this.phones=phones;
    }

    public Map<String, Integer> getrefs(){
        return refs;
    }

    public void setrefs(Map<String, Integer> refs){
        this.refs=refs;
    }

    public Properties getmyprops(){
        return myprops;
    }

    public void setMyprops(Properties myprops){
        this.myprops=myprops;
    }

    public Address getaddress(){
        return address;
    }

    public void setaddress(Address address){
        this.address=address;
    }

    public List<Account> getaccounts(){
        return Address;
    }

    public void setaccounts(List<Account> accounts){
        this.accounts=accounts;
    }

    @Override 
    public String toString(){
        return "Customer [ cid= "+ cid +"cname= "+ cname + "email= "+ email+ "phone= "+phone+"]";
    }
}