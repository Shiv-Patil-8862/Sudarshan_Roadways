package com.example.sudharshanlogistics.Service;


import java.util.List;

public interface EmailService {

    void sendInvoiceEmail(List<String> recipients, String subject, String body, byte[] attachment, String attachmentName);

}