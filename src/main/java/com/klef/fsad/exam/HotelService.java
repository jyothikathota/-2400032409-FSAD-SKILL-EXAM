package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HotelService 
{
    @Autowired
    HotelRepository repo;

    // Add Hotel
    public Hotel addHotel(Hotel h)
    {
        return repo.save(h);
    }

    // Update Hotel
    public Hotel updateHotel(int id,Hotel h)
    {
        Hotel hotel = repo.findById(id).orElse(null);

        if(hotel!=null)
        {
            hotel.setName(h.getName());
            hotel.setDate(h.getDate());
            hotel.setStatus(h.getStatus());
            hotel.setLocation(h.getLocation());
            hotel.setPrice(h.getPrice());
        }

        return repo.save(hotel);
    }
}