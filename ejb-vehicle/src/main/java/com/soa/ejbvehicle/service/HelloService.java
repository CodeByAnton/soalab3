package com.soa.ejbvehicle.service;

import jakarta.ejb.Remote;

@Remote
public interface HelloService {
    String hello();
}
