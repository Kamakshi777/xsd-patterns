package com.example.mapofobjects;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

import java.io.StringReader;

import com.example.objectresponse.XmlValidator;

public class Main4 {
	public static final String xml = """
            <response xmlns="http://example.com/schema">
  <entry>
    <key>user1</key>
    <value>
      <name>John Doe</name>
      <email>john.doe@example.com</email>
      <age>30</age>
      <phoneNumber>+911234567890</phoneNumber>
    </value>
  </entry>
  <entry>
    <key>user2</key> 
    <value>
      <name>Jane Smith</name>
      <email>jane.smith@example.com</email>
      <age>25</age>
    </value>
  </entry>
  <entry>
    <key>user3</key>
    <value>
      <name>Bob Brown</name>
      <email>bob.brown@example.com</email>
      <age>40</age>
      <phoneNumber>+919876543210</phoneNumber>
    </value>
  </entry>
</response>

            """;
	
	
    public static void main(String[] args) throws Exception {

    	

        String xsdPath = "C:/techteztasks/SOAPJAXBPARSER/src/com/example/mapofobjects/mapobjectresponse.xsd";
        XmlValidator validator = new XmlValidator(xsdPath);

        if (validator.isValidFromString(xml)) {
            System.out.println("XML is valid.");

            JAXBContext context = JAXBContext.newInstance(Response.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            Response response = (Response) unmarshaller.unmarshal(new StringReader(xml));

            System.out.println(" Parsed Map Entries:");
            for (EntryType entry : response.getEntry()) {
                System.out.println("Key: " + entry.getKey());
                PersonType person = entry.getValue();
                System.out.println("   Name: " + person.getName());
                System.out.println("   Email: " + person.getEmail());
                System.out.println("   Age: " + person.getAge());
                System.out.println("   Phone: " + (person.getPhoneNumber() != null ? person.getPhoneNumber() : "Nothing"));
            }

        } else {
            System.out.println("XML is not valid.");
        }
    }
}
