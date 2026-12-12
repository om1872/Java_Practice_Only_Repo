package patterns.adapter.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import patterns.adapter.JsonFormatting;
import patterns.adapter.IXmlDataAdapter;
import patterns.adapter.third_party.XMLDataProvider;

public class XMLDataProviderAdapter implements IXmlDataAdapter {
    private final XMLDataProvider xmlDataProvider;

    public XMLDataProviderAdapter(XMLDataProvider xmlDataProvider) {
        this.xmlDataProvider = xmlDataProvider;
    }

    @Override
    public String getJSONData() {
        String xmlData = xmlDataProvider.getXMLData();
        xmlData = trimXmlProlog(xmlData);
        if (xmlData == null) {
            return null;
        }

        Map<String, String> fields = parseLeafElements(xmlData);
        if (fields == null) {
            return null;
        }
        return JsonFormatting.objectFromMap(fields);
    }

    /**
     * Stack-based walk: collects leaf element names → text (demo parser, not production-grade).
     */
    private Map<String, String> parseLeafElements(String xmlData) {
        String startingTagRegex = "<[a-zA-Z]+";

        int firstClose = xmlData.indexOf('>');
        if (firstClose < 0) {
            return null;
        }

        String startTag = xmlData.substring(0, firstClose);
        xmlData = xmlData.substring(firstClose + 1);

        if (!startTag.matches(startingTagRegex)) {
            System.out.println("Invalid XML in XMLDataProviderAdapter.parseLeafElements");
            return null;
        }

        startTag = startTag.substring(1);

        Map<String, String> fields = new LinkedHashMap<>();
        Stack<String> stack = new Stack<>();
        stack.push(startTag);

        while (!stack.isEmpty()) {
            xmlData = xmlData.trim();
            if (xmlData.startsWith("<")) {
                if (xmlData.startsWith("</")) {
                    stack.pop();
                    xmlData = xmlData.substring(xmlData.indexOf('>') + 1);
                    continue;
                }
                String nextTag = xmlData.substring(0, xmlData.indexOf('>'));
                if (nextTag.matches(startingTagRegex)) {
                    xmlData = xmlData.substring(xmlData.indexOf('>') + 1);
                    nextTag = nextTag.substring(1);
                    stack.push(nextTag);
                } else {
                    return null;
                }
            } else if (xmlData.startsWith("\n")) {
                xmlData = xmlData.substring(xmlData.indexOf('\n') + 1);
            } else {
                int valueEnd = xmlData.indexOf('<');
                if (valueEnd < 0) {
                    return null;
                }
                String value = xmlData.substring(0, valueEnd).trim();
                String key = stack.peek();
                xmlData = xmlData.substring(valueEnd);
                fields.put(key, value);
            }
        }

        return fields;
    }

    private String trimXmlProlog(String xmlData) {
        if (!xmlData.startsWith("<?xml")) {
            return xmlData;
        }
        int prologEnd = xmlData.indexOf("?>");
        if (prologEnd < 0 || prologEnd + 2 > xmlData.length()) {
            System.out.println("Invalid XML prolog in XMLDataProviderAdapter.trimXmlProlog");
            return null;
        }
        return xmlData.substring(prologEnd + 2);
    }
}