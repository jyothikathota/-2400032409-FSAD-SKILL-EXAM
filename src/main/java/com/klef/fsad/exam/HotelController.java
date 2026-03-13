package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HotelController 
{
    @Autowired
    HotelService service;

    // POST - Add Hotel
    @PostMapping("/addhotel")
    public Hotel addHotel(@RequestBody Hotel h)
    {
        return service.addHotel(h);
    }

    // PUT - Update Hotel
    @PutMapping("/updatehotel/{id}")
    public Hotel updateHotel(@PathVariable int id,@RequestBody Hotel h)
    {
        return service.updateHotel(id,h);
    }
}