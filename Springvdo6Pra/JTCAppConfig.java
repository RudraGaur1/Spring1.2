import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.Properties;
import java.util.TreeMap;
import java.util.List;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JTCAppConfig{

    @Bean("myemails")
    //Scope("")
    public List<String> getEmails(){
        System.out.println("Get Emails");
        List<String> email= new ArrayList<>();
        email.add("rudra1@gmail.com");
        email.add("rudra2@gmail.com");
        email.add("rudra3@gmail.com");
        email.add("rudra4@gmail.com");
        email.add("rudra5@gmail.com");

        return email;
    }

    @Bean("myphones")

    public Set<Integer> getphones(){
        System.out.println("Get Phones");

        Set<Integer> phns = new Treeset<>();
        phns.add(555);
        phns.add(585);
        phns.add(575);
        phns.add(556);
    
        return phns;
    }

    @Bean("myrefs")
    public Map<String, Integer> getmyrefs(){
        System.out.println("Get Myrefs");
        Map<String,Integer> refs= new TreeMap<>();
        
    }


}