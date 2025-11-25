package com.example.patternresponse;

public class MainXmlString {
    public static void main(String[] args) {
        String xml = """
            <NumberPortabilityData xmlns="http://example.com/npdata"
                                   xmlns:phone="http://example.com/phone"
                                   xmlns:port="http://example.com/port">
              
              <phoneNumber xmlns:phone="http://example.com/phone">
                <phone:number>9876543210</phone:number>
                <phone:currentCarrier>Airtel</phone:currentCarrier>
                <phone:newCarrier>Jio</phone:newCarrier>
              </phoneNumber>
              
              <phoneNumber xmlns:phone="http://example.com/phone">
                <phone:number>9123456789</phone:number>
                <phone:currentCarrier>Vodafone</phone:currentCarrier>
              </phoneNumber>
              
              <portRequest xmlns:port="http://example.com/port">
                <port:requestId>REQ12345</port:requestId>
                <port:phoneNumberRef>9876543210</port:phoneNumberRef>
              </portRequest>
              
              <portRequest xmlns:port="http://example.com/port">
                <port:requestId>REQ67890</port:requestId>
                <port:phoneNumberRef>9123456789</port:phoneNumberRef>
              </portRequest>
              
            </NumberPortabilityData>
            """;

        System.out.println(xml);
    }
}
