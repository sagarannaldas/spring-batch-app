package com.sagarannaldas.spring.batch.app.config;

import com.sagarannaldas.spring.batch.app.entity.Customer;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {
    @Override
    public @Nullable Customer process(Customer item) throws Exception {
        if (item.getCountry().equals("United States")) {
            return item;
        } else {
            return null;
        }
//        return item;
    }
}
