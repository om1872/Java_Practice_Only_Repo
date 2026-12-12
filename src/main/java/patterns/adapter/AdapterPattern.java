package patterns.adapter;

import patterns.adapter.impl.ObjectDataProviderAdapter;
import patterns.adapter.impl.XMLDataProviderAdapter;
import patterns.adapter.third_party.ObjectDataProvider;
import patterns.adapter.third_party.XMLDataProvider;
import patterns.adapter.third_party.impl.SimpleObjectDataProviderImpl;
import patterns.adapter.third_party.impl.SimpleXMLDataProviderImpl;

public class AdapterPattern {
    public static void main(String[] args) {
        XMLDataProvider xmlDataProvider = new SimpleXMLDataProviderImpl();
        ObjectDataProvider objectDataProvider = new SimpleObjectDataProviderImpl();

        IXmlDataAdapter xmlDataProviderAdapter = new XMLDataProviderAdapter(xmlDataProvider);
        IObjectDataAdapter objectDataProviderAdapter = new ObjectDataProviderAdapter(objectDataProvider);

        Client reportsClient = new Client(xmlDataProviderAdapter, objectDataProviderAdapter);

        reportsClient.getReportsDataFromXMLProvider();
        reportsClient.getReportsDataFromObjectDataProvider();
    }
}
