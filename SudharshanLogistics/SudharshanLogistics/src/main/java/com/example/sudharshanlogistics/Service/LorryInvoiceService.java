package com.example.sudharshanlogistics.Service;

// import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.sudharshanlogistics.Entity.Dtos.lorryrInvoice.LorryReceiptRequestDto;
import com.example.sudharshanlogistics.Entity.Dtos.lorryrInvoice.LorryReceiptResponseDto;

public interface LorryInvoiceService {
    LorryReceiptResponseDto createLorryReceipt(LorryReceiptRequestDto dto);

    LorryReceiptResponseDto getLorryReceiptById(UUID id);

    LorryReceiptResponseDto getLorryReceiptByInvoiceNumber(String invoiceNumber);

    Page<LorryReceiptResponseDto> getAllLorryReceipts(Pageable pageable);

    LorryReceiptResponseDto updateLorryReceiptStatus(UUID id, String status);

    LorryReceiptResponseDto updateLorryReceipt(UUID id, LorryReceiptRequestDto dto);

    void deleteLorryReceipt(UUID id);

    void sendInvoiceWithPdf(UUID id);

    // List<com.example.sudharshanlogistics.Entity.Dtos.lorryrInvoice.LorryInvoiceDetailsResponse>
    // getLorryInvoiceDetails(
    // UUID consignerId, UUID consigneeId);
}
