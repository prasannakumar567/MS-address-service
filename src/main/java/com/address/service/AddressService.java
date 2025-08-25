package com.address.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.address.entity.Address;
import com.address.repository.AddressRepository;
import com.address.request.CreateAddressRequest;
import com.address.response.AddressResponse;

@Service
public class AddressService {
	
	Logger log = LoggerFactory.getLogger(AddressService.class);
	
	@Autowired
	private AddressRepository addressRepository;
	
	public AddressResponse createAddress(CreateAddressRequest createAddressRequest) {
		Address address = new Address();
		address.setCity(createAddressRequest.getCity());
		address.setStreet(createAddressRequest.getStreet());
		addressRepository.save(address);
		return new AddressResponse(address);
	}

	public AddressResponse getById(long id) {
		log.info("ID ::: " +id);
		Address address = addressRepository.findById(id).get();
		return new AddressResponse(address);
	}
	
}
