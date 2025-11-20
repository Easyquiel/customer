package org.acme.repositories;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.acme.entites.Customer;

import java.util.List;

@ApplicationScoped
public class CustomerRepository {

    @Inject
    EntityManager em;

    @Transactional
    public void createdCustomer(Customer c) {
        em.persist(c);
    }

    @Transactional
    public void deleteCustomer(Customer c) {
        if (!em.contains(c)) {
            c = em.merge(c);
        }
        em.remove(c);
    }

    @Transactional
    public List<Customer> listCustomer() {
        return em.createQuery("SELECT c FROM Customer c", Customer.class).getResultList();
    }

    @Transactional
    public Customer findCustomer(Long id) {
        return em.find(Customer.class, id);
    }

    @Transactional
    public void updateCustomer(Customer c) {
        em.merge(c);
    }
}
