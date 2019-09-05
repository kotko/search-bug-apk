package me.tomassetti.examples;


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;

public class ReadManifest {

//    static ArrayList<String> arrlist;


    public static ArrayList main(String path) {
        ArrayList<String> arrlist = new ArrayList<String>();

        try {

            File fXmlFile = new File(path);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(fXmlFile);

            doc.getDocumentElement().normalize();

//            System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

            NodeList nList = doc.getElementsByTagName("activity");

//            System.out.println("----------------------------");

            for (int temp = 0; temp < nList.getLength(); temp++) {

                Node nNode = nList.item(temp);

//                System.out.println("\nCurrent Element :" + nNode.getNodeName());

                if (nNode.getNodeType() == Node.ELEMENT_NODE) {

                    Element eElement = (Element) nNode;

//                    Object intentFilter = eElement.getElementsByTagName("intent-filter").item(0);
                    Object exported = eElement.getAttribute("android:exported");
                    if(exported.equals("true") || nNode.getFirstChild() != null){
//                        System.out.println("Name : " + eElement.getAttribute("android:name"));
//                        System.out.println("Activity has exported");

//                        panda.keyboard.emoji.theme


                        String[] bits = eElement.getAttribute("android:name").split("\\.");
                        String ActivityName = bits[bits.length-1];

                        arrlist.add(ActivityName.toString());

                    }

//                    System.out.println("Exported : " + eElement.getElementsByTagName("firstname").item(0).getTextContent());
//                    System.out.println("Last Name : " + eElement.getElementsByTagName("lastname").item(0).getTextContent());
//                    System.out.println("Nick Name : " + eElement.getElementsByTagName("nickname").item(0).getTextContent());
//                    System.out.println("Salary : " + eElement.getElementsByTagName("salary").item(0).getTextContent());

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrlist;

    }

}