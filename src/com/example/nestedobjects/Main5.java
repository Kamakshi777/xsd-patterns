//package com.example.nestedobjects;
//
//
//
//import jakarta.xml.bind.JAXBContext;
//import jakarta.xml.bind.JAXBElement;
//import jakarta.xml.bind.Unmarshaller;
//
//import java.io.StringReader;
//
////import com.example.objectresponse.XmlValidator; 
//
//public class Main5 {
//    public static final String xml = """
//            <response xmlns="http://example.com/response"
//          xmlns:types="http://example.com/types"
//          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
//          xsi:schemaLocation="
//              http://example.com/response response.xsd
//              http://example.com/types types.xsd"
//          version="1.0">
//
//  <customer id="CUST1001" status="ACTIVE">
//    <types:firstName>John</types:firstName>
//    <types:lastName>Doe</types:lastName>
//    <types:email>john.doe@example.com</types:email>
//  </customer>
//
//  <customer id="CUST1002" status="INACTIVE">
//    <types:firstName>Jane</types:firstName>
//    <types:lastName>Smith</types:lastName>
//    <types:email>jane.smith@example.com</types:email>
//  </customer>
//
//  <order id="ORD001" date="2025-10-04">
//    <types:item>
//      <types:name>Laptop</types:name>
//      <types:price currency="USD">899.99</types:price>
//    </types:item>
//    <types:item>
//      <types:name>Mouse</types:name>
//      <types:price currency="USD">25.00</types:price>
//    </types:item>
//  </order>
//
//</response>
//
//            """;
//    
//    
//
//    public static final String xsdPath = "C:/techteztasks/SOAPJAXBPARSER/src/com/example/nestedobjects/response.xsd";
//    
//    
//    public static void main(String[] args) throws Exception {
//
// 
//
//
//        XmlValidator validator = new XmlValidator(xsdPath);
//
//        if (validator.isValidFromString(xml)) {
//            System.out.println("XML is valid.");
//
//            
//            JAXBContext context = JAXBContext.newInstance(ResponseType.class);
//            Unmarshaller unmarshaller = context.createUnmarshaller();
//
//            JAXBElement<ResponseType> root = (JAXBElement<ResponseType>) unmarshaller.unmarshal(new StringReader(xml));
//            ResponseType response = root.getValue();
//
//            System.out.println("Parsed Customers:");
//            for (CustomerType customer : response.getCustomer()) {
//                System.out.println("Customer ID: " + customer.getId());
//                System.out.println("  Name: " + customer.getFirstName() + " " + customer.getLastName());
//                System.out.println("  Email: " + customer.getEmail());
//                System.out.println("  Status: " + customer.getStatus());
//                System.out.println();
//            }
//
//            System.out.println("Parsed Orders:");
//            for (OrderType order : response.getOrder()) {
//                System.out.println("Order ID: " + order.getId());
//                System.out.println("Order Date: " + order.getDate());
//                System.out.println("Items:");
//                for (ItemType item : order.getItem()) {
//                    System.out.println("  Item Name: " + item.getName());
//                    System.out.println("  Price: " + item.getPrice().getValue() + " " + item.getPrice().getCurrency());
//                }
//                System.out.println();
//            }
//
//        } else {
//            System.out.println("XML is not valid.");
//        }
//    }
//}
