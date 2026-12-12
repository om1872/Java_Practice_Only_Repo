package patterns.adapter.third_party.impl;

import patterns.adapter.third_party.XMLDataProvider;

public class SimpleXMLDataProviderImpl implements XMLDataProvider {
    @Override
    public String getXMLData() {
       String xmlData = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
       xmlData += """
               <user>
                <name>John</name>
                <surname>Doe</surname>
                <age>23</age>
               </user>
               """;
        return xmlData;
    }
}
