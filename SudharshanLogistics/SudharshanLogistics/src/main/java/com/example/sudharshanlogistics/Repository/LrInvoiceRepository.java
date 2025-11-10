package com.example.sudharshanlogistics.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.sudharshanlogistics.Entity.LrRecepit;

@Repository
public interface LrInvoiceRepository extends JpaRepository<LrRecepit, UUID> {

        boolean existsByInvoiceNo(String invoiceNo);

        @Query("select count(e) > 0 from LrRecepit e where e.cNoteNo = ?1")
        boolean existsByCNoteNo(String cNoteNo);

        @Query("select max(e.cNoteNo) from LrRecepit e")
        String findMaxCNoteNo();

        @Modifying(clearAutomatically = true)
        @Query("UPDATE LrRecepit l SET l.date = :date,l.vehicleNumber=:vehicleNumber,l.startLocation=:startLocation,l.endLocation=:endLocation,l.consignorAddress=:consignorAddress,l.consigneeAddress=:consigneeAddress,l.itemQuantity=:itemQuantity,l.itemDescription=:itemDescription,l.actualWeight=:actualWeight,l.chargebleWeight=:chargebleWeight, l.paymentMode = :paymentMode, l.insured = :insured, l.doorDeliveryCharge = :doorDeliveryCharge, l.doorPickupCharge = :doorPickupCharge, l.hamaliCharge = :hamaliCharge, l.statisticalCharge = :statisticalCharge, l.serviceCharge = :serviceCharge, l.totalFreight = :totalFreight, l.invoiceNo = :invoiceNo, l.invoiceValue = :invoiceValue, l.amountInWords = :amountInWords WHERE l.id = :id")
        int updateLrInvoiceFields(UUID id, LocalDate date, String vehicleNumber, String startLocation,
                        String endLocation, String consignorAddress, String consigneeAddress, double itemQuantity,
                        String itemDescription, String actualWeight, String chargebleWeight,
                        LrRecepit.PaymentMode paymentMode, boolean insured,
                        double doorDeliveryCharge, double doorPickupCharge, double hamaliCharge,
                        double statisticalCharge,
                        double serviceCharge, double totalFreight, String invoiceNo, double invoiceValue,
                        String amountInWords);

        List<LrRecepit> findByBranch_BranchCodeAndDateBetween(String branchCode, LocalDate startDate,
                        LocalDate endDate);

        // @Query("SELECT new
        // com.example.sudharshanlogistics.Entity.Dtos.RouteItemVehicleResponse(r.startLocation,
        // r.endLocation, i.itemQuantity, i.itemDescription, v.vehicleNumber) "
        // +
        // "FROM Item i " +
        // "JOIN i.route r " +
        // "JOIN r.consignerId consigner " +
        // "JOIN r.consigneeId consignee " +
        // "JOIN r.vehicle v " +
        // "WHERE r.consignerId.id = :consignerId AND r.consigneeId.id = :consigneeId")
        // List<com.example.sudharshanlogistics.Entity.Dtos.RouteItemVehicleResponse>
        // findRouteItemVehicleDetailsByConsignerAndConsignee(
        // UUID consignerId, UUID consigneeId);
}
