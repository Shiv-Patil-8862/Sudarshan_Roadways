package com.example.sudharshanlogistics.Entity.Dtos.Branch;

import java.util.UUID;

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
public class BranchResponceDto {

  private UUID branchId;
  private String branchCode;
  private String branchName;
}
