package com.example.schoolmanagementsoftware.Service;
import com.example.schoolmanagementsoftware.API.ApiException;
import com.example.schoolmanagementsoftware.DTOs.AddressDTO;
import com.example.schoolmanagementsoftware.Model.Address;
import com.example.schoolmanagementsoftware.Model.Teacher;
import com.example.schoolmanagementsoftware.Repository.AddressRepository;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final TeacherRepository teacherRepository;
    private final AddressRepository addressRepository;

    public void addAddress(AddressDTO address) {
        Teacher teacher = teacherRepository.findTeacherById(address.getTeacherId());
        if (teacher == null) {
            throw new ApiException("Teacher with id " + address.getTeacherId() + " does not exist");
        }
        if (teacher.getAddress() != null) {
            throw new ApiException("Teacher already has an address");
        }
        Address newAddress = new Address(null, address.getArea(), address.getStreet(), address.getBuildingNumber(), teacher);

        addressRepository.save(newAddress);
    }

    public void updateAddress(AddressDTO dto) {
        Address old = addressRepository.findAddressById(dto.getTeacherId());
        if (old == null) {
            throw new ApiException("Address for teacher id " + dto.getTeacherId() + " not found");
        }
        old.setArea(dto.getArea());
        old.setStreet(dto.getStreet());
        old.setBuildingNumber(dto.getBuildingNumber());
        addressRepository.save(old);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);
        if (address == null) {
            throw new ApiException("Address for teacher id " + teacherId + " not found");
        }
        addressRepository.delete(address);
    }


    public Address getAddress(Integer teacherId) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        if (teacher == null) {
            throw new ApiException("Teacher with id " + teacherId + " does not exist");
        }
        return teacher.getAddress();
    }
}
