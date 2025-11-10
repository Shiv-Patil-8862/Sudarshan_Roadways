package com.example.sudharshanlogistics.Entity.Dtos.Party;

import java.util.UUID;

// import jakarta.validation.constraints.NotNull;
// import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PartyRequestDto {

  // private String partyCode;

  private String partyName;

  private String partyNumber;

  private String partyAddress;

  private String gstNumber;

  // private String district;
  // private String division;

  // @NotNull(message = "Pin code is required")
  // private String pinCode;

  private String stateCode;

  private String vendorMailId;

  private UUID branchId;

}
