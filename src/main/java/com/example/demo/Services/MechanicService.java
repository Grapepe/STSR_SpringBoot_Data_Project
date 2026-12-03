package com.example.demo.Services;

import com.example.demo.Entities.GameEntities.Mechanic;
import com.example.demo.Exceptions.EntityNotFoundException;
import com.example.demo.Repositories.MechanicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MechanicService
{
    private MechanicRepository mechanicRepository;

    public List<Mechanic> getAllMechanics()
    {
        return mechanicRepository.findAll();
    }

    public Mechanic getMechanicById(Long id)
    {
        return mechanicRepository.findById(id).
                                  orElseThrow(() -> new EntityNotFoundException("Mechanic with id " + id + " not found"));
    }
    public Mechanic getMechanic(Long id)
    {
        return getMechanicById(id);
    }

    @Transactional
    public Mechanic updateMechanic(Long updateId, String newTitle, String newDescription)
    {
        Mechanic mechanicForUpdate = getMechanicById(updateId);
        mechanicForUpdate.setTitle(newTitle);
        mechanicForUpdate.setDescription(newDescription);
        return mechanicRepository.save(mechanicForUpdate);
    }

    @Transactional
    public void deleteMechanic(Long delId)
    {
        Mechanic mechanicForDelete = getMechanicById(delId);
        if(mechanicForDelete != null)
        {
            mechanicRepository.delete(mechanicForDelete);
        }
    }
}
