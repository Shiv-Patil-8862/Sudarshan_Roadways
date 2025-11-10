package com.example.sudharshanlogistics.Entity.Dtos.Party;

import java.util.UUID;

import com.example.sudharshanlogistics.Entity.Dtos.Branch.BranchResponceDto;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PartyResponseDto {

  private UUID id;
  // private String partyCode;
  private String partyName;
  private String partyNumber;
  private String partyAddress;
  private String gstNumber;
  // private String district;
  // private String pinCode;
  private String stateCode;
  private String vendorMailId;
  // private String division;
  private BranchResponceDto branchDto;

}
