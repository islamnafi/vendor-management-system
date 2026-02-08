package com.nafi.vendor_management_system.controller;

import com.nafi.vendor_management_system.model.CloudVendor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIService {

    CloudVendor cloudVendor;

    @GetMapping("{vendorID}")
    public CloudVendor getCloudVendorDetails(String vendorID){

        return cloudVendor;

//        return new CloudVendor("C1","Vendor 1","Address One","xxxx");
    }

    @PostMapping
    public String createCloudVendorDetails(@RequestBody CloudVendor cloudVendor){
        this.cloudVendor = cloudVendor;
        return "The new cloud vendor has been added.";
    }

}
