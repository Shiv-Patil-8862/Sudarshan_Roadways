package com.example.sudharshanlogistics.Entity.Dtos.LrInvoice;

import java.time.LocalDate;
// import java.util.List;
import java.util.UUID;

import com.example.sudharshanlogistics.Entity.Dtos.Branch.BranchResponceDto;
import com.example.sudharshanlogistics.Entity.Dtos.Party.PartyResponseDto;
// import com.example.sudharshanlogistics.Entity.Dtos.Item.ItemResponseDto;
import com.example.sudharshanlogistics.Entity.LrRecepit.PaymentMode;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LrInvoiceResponseDto {

  private UUID id;
  private String cNoteNo;
  private LocalDate date;
  private String vehicleNumber;

  private String startLocation;
  private String endLocation;
  private PartyResponseDto consignorName;
  private PartyResponseDto consigneeName;
  private double itemQuantity;
  private String itemDescription;
  private String actualWeight;
  private String chargebleWeight;
  private PaymentMode paymentMode;
  private boolean insured;
  // private List<ItemResponseDto> items;
  private double doorDeliveryCharge;
  private double doorPickupCharge;
  private double hamaliCharge;
  private double statisticalCharge;
  private double serviceCharge;
  private double totalFreight;
  private String invoiceNo;
  private double invoiceValue;
  private String amountInWords;
  private String transportId;
  private BranchResponceDto branch;
}
