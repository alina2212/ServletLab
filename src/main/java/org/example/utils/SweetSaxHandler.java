package org.example.utils;

import org.example.model.Sweet;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SweetSaxHandler extends DefaultHandler {

    private List<Sweet> sweets = new ArrayList<>();
    private Sweet currentSweet;
    private StringBuilder content;

    public List<Sweet> getSweets() {
        return sweets;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if ("sweet".equalsIgnoreCase(qName)) {
            currentSweet = new Sweet();
        }
        content = new StringBuilder();
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if ("sweet".equalsIgnoreCase(qName)) {
            sweets.add(currentSweet);
        } else if ("name".equalsIgnoreCase(qName)) {
            currentSweet.setName(content.toString());
        } else if ("description".equalsIgnoreCase(qName)) {
            currentSweet.setDescription(content.toString());
        } else if ("price".equalsIgnoreCase(qName)) {
            currentSweet.setPrice(new BigDecimal(content.toString()));
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        content.append(ch, start, length);
    }
}
