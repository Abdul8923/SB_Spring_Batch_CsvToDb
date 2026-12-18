package in.ashokit.config;

import in.ashokit.entity.Customer;
import org.springframework.batch.item.ItemProcessor;

public class CustomerProcessor implements ItemProcessor<Customer,Customer> {
    @Override
    public Customer process(Customer item) throws Exception {
        //logic
//        if(item.getSex().equals("male")){
//         return item;
//        }
        return item;
    }
}
