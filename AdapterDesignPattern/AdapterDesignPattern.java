package AdapterDesignPattern;

public class AdapterDesignPattern {

    // ================= TARGET INTERFACE =================
    interface IReports {
        String getJsonData(String data);
    }

    // ================= ADAPTEE =================
    class XmlDataProvider {

        String getXmlData(String text) {

            String curr[] = text.split(":");

            String name = curr[0];
            String id = curr[1];

            return "<user>\n"
                    + "   <name>" + name + "</name>\n"
                    + "   <id>" + id + "</id>\n"
                    + "</user>";
        }
    }

    // ================= ADAPTER =================
    class XmlDataProviderAdapter implements IReports {

        XmlDataProvider xm;

        XmlDataProviderAdapter(XmlDataProvider x) {
            this.xm = x;
        }

        @Override
        public String getJsonData(String data) {

            // Getting XML data from adaptee
            String xml = xm.getXmlData(data);

            // Convert input into JSON format
            String curr[] = data.split(":");

            String name = curr[0];
            String id = curr[1];

            return "{\n"
                    + "   \"name\" : \"" + name + "\",\n"
                    + "   \"id\" : \"" + id + "\"\n"
                    + "}";
        }
    }

    // ================= CLIENT =================
    public static void main(String[] args) {

        AdapterDesignPattern ad = new AdapterDesignPattern();

        // Adaptee object
        XmlDataProvider xmlProvider = ad.new XmlDataProvider();

        // Adapter object
        IReports adapter = ad.new XmlDataProviderAdapter(xmlProvider);

        String data = "Arnab:101";

        // Client uses JSON interface
        String json = adapter.getJsonData(data);

        System.out.println("Converted JSON Data:");
        System.out.println(json);

        // Original XML
        System.out.println("\nOriginal XML Data:");
        System.out.println(xmlProvider.getXmlData(data));
    }
}