package org.acme.resteasyjackson;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entites.Customer;
import org.acme.repositories.CustomerRepository;

import java.util.List;

@Path("/customer")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerApi {

    @Inject
    CustomerRepository cr;

    @GET
    public List<Customer> list() {
        return cr.listCustomer();
    }

    @GET
    @Path("/{id}")
    public Customer getById(@PathParam("id") Long id) {
        return cr.findCustomer(id);
    }

    @POST
    public Response add(Customer c) {
        cr.createdCustomer(c);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        Customer customer = cr.findCustomer(id);
        if (customer != null) {
            cr.deleteCustomer(customer);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Customer c) {
        try {
            Customer existingCustomer = cr.findCustomer(id);
            if (existingCustomer != null) {
                existingCustomer.setCode(c.getCode());
                existingCustomer.setName(c.getName());
                existingCustomer.setPhone(c.getPhone());
                existingCustomer.setAddress(c.getAddress());

                cr.updateCustomer(existingCustomer);
                return Response.ok(existingCustomer).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }
}
