package patterns.adapter;

public class Client {
    IXmlDataAdapter xmlDataProviderAdapter;
    IObjectDataAdapter objectDataProviderAdapter;

    public Client(IXmlDataAdapter xmlDataProviderAdapter, IObjectDataAdapter objectDataProviderAdapter) {
        this.xmlDataProviderAdapter = xmlDataProviderAdapter;
        this.objectDataProviderAdapter = objectDataProviderAdapter;
    }

    public void getReportsDataFromXMLProvider() {
        String data = xmlDataProviderAdapter.getJSONData();
        System.out.println("Fetched data from XML provider:\n" + data);
    }

    public void getReportsDataFromObjectDataProvider() {
        String data = objectDataProviderAdapter.getJSONData();
        System.out.println("Fetched data from object provider:\n" + data);
    }
}
