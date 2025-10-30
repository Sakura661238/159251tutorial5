package nz.ac.massey.cs.rss.runner;

import nz.ac.massey.cs.sdc.parsers.Rss;
import nz.ac.massey.cs.sdc.parsers.RssChannel;
import nz.ac.massey.cs.sdc.parsers.RssItem;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.util.List;

/**
 * A parser class to read and extract information from RSS XML files using JAXB-generated classes.
 */
public class RssRunner {

    public static void main(String[] args) {
        try {
            // Create JAXB context, specifying the generated package
            JAXBContext jaxbContext = JAXBContext.newInstance("nz.ac.massey.cs.sdc.parsers");

            // Create unmarshaller
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

            // Parse the RSS file
            //String rssUrl = "https://www.rnz.co.nz/rss/media-technology.xml"; // Network RSS Address
            //String rssUrl = "http://rss.sina.com.cn/news/marquee/ddt.xml";//Optional exercise
            /*URL url = new URL(rssUrl);
            InputStream inputStream = url.openStream();*/ // Obtain the network input stream (Optional exercise)
            File xmlFile = new File("media-technology.xml");
            Rss rss = (Rss) unmarshaller.unmarshal(xmlFile);
            /*Rss rss =(Rss) unmarshaller.unmarshal(url);*/ //Optional exercise

            // Output basic RSS information
            System.out.println("RSS Version: " + rss.getVersion());

            // Get channel information
            RssChannel channel = rss.getChannel();
            if (channel != null) {
                System.out.println("\nChannel Information:");
                printChannelInfo(channel);

                // Get and output all items
                List<RssItem> items = channel.getItem();
                System.out.println("\nItem List (" + items.size() + " items):");
                for (int i = 0; i < items.size(); i++) {
                    System.out.println("\nItem " + (i + 1) + ":");
                    printItemInfo(items.get(i));
                }
            }

        } catch (JAXBException /*| IOException*/ e) {
            e.printStackTrace();
        }
    }

    /**
     * Print channel information
     * @param channel The RssChannel object containing channel data
     */
    private static void printChannelInfo(RssChannel channel) {
        // Extract key information from the titleOrLinkOrDescription list
        for (Object obj : channel.getTitleOrLinkOrDescription()) {
            if (obj instanceof JAXBElement) {
                JAXBElement<?> element = (JAXBElement<?>) obj;
                String name = element.getName().getLocalPart();
                Object value = element.getValue();

                switch (name) {
                    case "title":
                        System.out.println("Title: " + value);
                        break;
                    case "link":
                        System.out.println("Link: " + value);
                        break;
                    case "description":
                        System.out.println("Description: " + value);
                        break;
                    case "copyright":
                        System.out.println("Copyright: " + value);
                        break;
                    case "ttl":
                        System.out.println("Cache Time: " + value + " minutes");
                        break;
                    // Add more fields as needed
                }
            }
        }
    }

    /**
     * Print item information
     * @param item The RssItem object containing item data
     */
    private static void printItemInfo(RssItem item) {
        for (Object obj : item.getTitleOrDescriptionOrLink()) {
            if (obj instanceof JAXBElement) {
                JAXBElement<?> element = (JAXBElement<?>) obj;
                String name = element.getName().getLocalPart();
                Object value = element.getValue();

                switch (name) {
                    case "title":
                        System.out.println("Title: " + value);
                        break;
                    case "description":
                        System.out.println("Description: " + value);
                        break;
                    case "pubDate":
                        System.out.println("Publication Date: " + value);
                        break;
                    case "link":
                        System.out.println("Link: " + value);
                        break;
                    case "guid":
                        System.out.println("Unique Identifier: " + value);
                        break;
                    // Add more fields as needed
                }
            }
        }
    }
}