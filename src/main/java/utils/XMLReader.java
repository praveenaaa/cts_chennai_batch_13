package utils;

import java.io.InputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

public class XMLReader {

    private static Document document;

    static {
        try {

            //  LOAD FROM CLASSPATH (CORRECT WAY)
            InputStream is = XMLReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata.xml");

            if (is == null) {
                throw new RuntimeException(
                        " testdata.xml not found in classpath");
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();
            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            document = builder.parse(is);
            document.getDocumentElement().normalize();

            System.out.println(" XML loaded successfully via ClassLoader");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Fetch value using XML tag name
     * Example: XMLReader.get("billingAddress")
     */
    public static String get(String tagName) {

        if (document == null) {
            throw new RuntimeException(" XML document not loaded");
        }

        return document
                .getElementsByTagName(tagName)
                .item(0)
                .getTextContent()
                .trim();
    }
}