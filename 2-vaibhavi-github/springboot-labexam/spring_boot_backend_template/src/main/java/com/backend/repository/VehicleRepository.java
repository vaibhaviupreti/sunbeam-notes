package com.backend.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.backend.dtos.VehicleSalesReportDTO;
import com.backend.entities.Vehicle;
//JpaRepository<EntityType, IdType>
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Fetch all vehicles for a given user id
    List<Vehicle> findByUserUid(Long uid); //user in vehicle

    // Fetch vehicle model + username for a given purchase date
    @Query("select v.model, v.user.userName from Vehicle v where v.purchaseDate = :date")
    List<Object[]> findVehicleModelAndUserNameByDate(@Param("date") LocalDate date);

    // Delete all vehicles for a given user
    int deleteByUserUserName(String userName);    
    int deleteByUserUid(Long uid);
    
//    custom query    
    @Query("""
            select new com.backend.dtos.VehicleSalesReportDTO(
                v.model,
                v.user.userName
            )
            from Vehicle v
            where v.purchaseDate = :date
        """)
        List<VehicleSalesReportDTO> getSalesReportByDate(
                @Param("date") LocalDate date);
}
