package com.example.setresponses;


import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import java.io.StringReader;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main2 {

    public static void main(String[] args) {

    	String validXml = """
    		    <setresponse xmlns="http://example.com/schema">
    		      <tags>
    		        <tag>java</tag>
    		        <tag>xml</tag>
    		      </tags>
    		    </setresponse>
    		    """;

    		String duplicateTagXml = """
    		    <setresponse xmlns="http://example.com/schema">
    		      <tags>
    		        <tag>java</tag>
    		        <tag>java</tag>
    		      </tags>
    		    </setresponse>
    		    """;

    		String invalidXml = """
    		    <setresponse xmlns="http://example.com/schema">
    		      <wrongtags>
    		        <tag>java</tag>
    		      </wrongtags>
    		    </setresponse>
    		    """;


     
        testXml( validXml);
        testXml( duplicateTagXml);
        testXml( invalidXml);
    }

    private static void testXml( String xml) {
    
        try {
            JAXBContext ctx = JAXBContext.newInstance(Setresponse.class);
            Unmarshaller um = ctx.createUnmarshaller();
            Setresponse response = (Setresponse) um.unmarshal(new StringReader(xml));

            // Custom validation
            validateResponse(response);

            System.out.println("Result: ✅ XML is valid!");
            System.out.println("Tags: " + response.getTags().getTag());

        } catch (JAXBException e) {
            System.out.println("Result: ❌ Structural Validation Failed");
            Throwable cause = e.getLinkedException() != null ? e.getLinkedException() : e;
            System.out.println("Error: " + cause.getMessage());
        } catch (ValidationException e) {
            System.out.println("Result: ⚠️ Business Validation Failed");
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Result: ❌ Unexpected Error");
            e.printStackTrace();
        }
    }

    private static void validateResponse(Setresponse response) throws ValidationException {
        if (response.getTags() == null || response.getTags().getTag() == null) {
            throw new ValidationException("Missing <tags> section");
        }

        List<String> tagList = response.getTags().getTag();
        if (tagList.isEmpty()) {
            throw new ValidationException("At least one <tag> is required");
        }

        Set<String> unique = new HashSet<>(tagList);
        if (unique.size() != tagList.size()) {
            throw new ValidationException("Duplicate <tag> values found");
        }
    }
}

// Simple custom exception
class ValidationException extends Exception {
    public ValidationException(String msg) {
        super(msg);
    }
}
