package com.auca.igikomera.service;

import com.auca.igikomera.model.Buyer;
import com.auca.igikomera.repository.BuyerRepository;
import com.auca.igikomera.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.auca.igikomera.repository.AnimalSaleRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BuyerService {

    @Autowired
    private BuyerRepository buyerRepository;
    @Autowired
    private SellerRepository sellerRepository;
    @Autowired
    private AnimalSaleRepository animalSaleRepository;

    public String save (Buyer buyer){
        buyerRepository.save(buyer);
        return "Buyer saved succesfully";

    }
    public List<Buyer> getAll(){
        return buyerRepository.findAll();

    }

    public Optional<Buyer> getById(UUID id){
        return buyerRepository.findById(id);

    }
    public String update(UUID id, Buyer newData) {
        Optional<Buyer> found = buyerRepository.findById(id);
        if (found.isEmpty()) {
            return "The buyer with that id does not exist";
        }
        Buyer buyer = found.get();
        buyer.setFirstName(newData.getFirstName());
        buyer.setLastName(newData.getLastName());
        buyer.setNationalId(newData.getNationalId());
        buyer.setPhone(newData.getPhone());
        buyer.setDistrict(newData.getDistrict());
        buyerRepository.save(buyer);
        return "Buyer updated successfully";
    }
    public String delete(UUID id) {
        if (!buyerRepository.existsById(id)) {
            return "The buyer with that id does not exist";
        }
        if (animalSaleRepository.existsByBuyerId(id)){
            return "That buyer has animal sales, delete them first";
        }
        buyerRepository.deleteById(id);
        return "Buyer deleted successfully";
        }

    public List<Buyer> getByLastName(String lastName) {
        return buyerRepository.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }
    public boolean sellerExists(UUID sellerId){
        return sellerRepository.existsById(sellerId);

    }

    public List<Buyer> getBuyersOfSeller(UUID sellerId){
        return buyerRepository.findBuyersOfSeller(sellerId);
    }



}
