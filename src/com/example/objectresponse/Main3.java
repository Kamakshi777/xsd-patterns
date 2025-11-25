package com.example.objectresponse;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;

public class Main3 {
  	public static final String personXml = """
            <objectresponse xmlns="http://example.com/person">
              <person>
                <name>Gopal Krishna</name>
                <age>22</age>
                <email>vyshnavi@example.com</email>
              </person>
            </objectresponse>
            """;

    	public static final String xsdAbsolutePath = "C:/techteztasks/SOAPJAXBPARSER/src/com/example/objectresponse/objectresponse.xsd";

    public static void main(String[] args) throws Exception {
  
        XmlValidator validator = new XmlValidator(xsdAbsolutePath);
        boolean isValid = validator.isValidFromString(personXml);

        if (isValid) {
            System.out.println("XML is valid against person.xsd.");

           
            JAXBContext context = JAXBContext.newInstance(Objectresponse.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            Objectresponse response = (Objectresponse) unmarshaller.unmarshal(new StringReader(personXml));

            PersonType person = response.getPerson();
            System.out.println(" Person Data:");
            System.out.println("Name : " + person.getName());
            System.out.println("Age  : " + person.getAge());
            System.out.println("Email: " + person.getEmail());

        } else {
            System.out.println(" XML is NOT valid.");
        }
    }
}
