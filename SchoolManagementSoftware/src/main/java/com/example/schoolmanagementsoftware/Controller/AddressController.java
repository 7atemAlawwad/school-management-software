package com.example.schoolmanagementsoftware.Controller;
import com.example.schoolmanagementsoftware.API.ApiResponse;
import com.example.schoolmanagementsoftware.DTOs.AddressDTO;
import com.example.schoolmanagementsoftware.Model.Address;
import com.example.schoolmanagementsoftware.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody AddressDTO dto) {
        addressService.addAddress(dto);
        return ResponseEntity.ok(new ApiResponse("Address added"));
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@Valid @RequestBody AddressDTO dto) {
        addressService.updateAddress(dto);
        return ResponseEntity.ok(new ApiResponse("Address updated"));
    }

    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<?> delete(@PathVariable Integer teacherId) {
        addressService.deleteAddress(teacherId);
        return ResponseEntity.ok(new ApiResponse("Address deleted"));
    }

    @GetMapping("/get/{teacherId}")
    public ResponseEntity<?> get(@PathVariable Integer teacherId) {
        Address address = addressService.getAddress(teacherId);
        if (address == null) {
            return ResponseEntity.ok(new ApiResponse("No address found for this teacher"));
        }
        return ResponseEntity.ok(address);
    }
}
