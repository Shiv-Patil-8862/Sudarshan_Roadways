package com.example.sudharshanlogistics.Entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Lr_Invoice")
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
public class LrRecepit extends Audit {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(unique = true)
  private String cNoteNo;

  @Column(nullable = false)
  private LocalDate date;

  private String vehicleNumber;

  private String startLocation;
  private String endLocation;

  @ManyToOne
  @JoinColumn(name = "consignor_id")
  private Party consignerId;

  @ManyToOne
  @JoinColumn(name = "consignee_id")
  private Party consigneeId;

  private String consignorAddress;
  private String consigneeAddress;

  @Enumerated(EnumType.STRING)
  private PaymentMode paymentMode;

  private boolean insured;

  private double itemQuantity;
  private String itemDescription;
  private String actualWeight;
  private String chargebleWeight;

  // @OneToMany(mappedBy = "lrInvoice")
  // private List<Item> items;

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

  @ManyToOne
  private Branch branch;

  public enum PaymentMode {
    CASH,
    TO_PAY,
    TBB
  }
}
