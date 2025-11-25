package com.example.objectresponse;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.*;
import org.xml.sax.SAXException;

public class XmlValidator {

    private final String xsdPath;

    public XmlValidator(String xsdPath) {
        this.xsdPath = xsdPath;
    }

    private Validator initValidator() throws SAXException {
        SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        File xsdFile = getFile(xsdPath);
        Source schemaFile = new StreamSource(xsdFile);
        Schema schema = factory.newSchema(schemaFile);
        return schema.newValidator();
    }

    private File getFile(String path) {
        File file = new File(path);
        if (!file.exists()) {
            throw new IllegalArgumentException("File not found: " + path);
        }
        return file;
    }

    public boolean isValidFromString(String xmlContent) throws IOException, SAXException {
        Validator validator = initValidator();
        try (Reader reader = new StringReader(xmlContent)) {
            validator.validate(new StreamSource(reader));
            return true;
        } catch (SAXException e) {
            System.out.println("Validation failed: " + e.getMessage());
            return false;
        }
    }
}

