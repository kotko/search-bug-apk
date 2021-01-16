package me.kotko.searchbugapk.support;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;

public class ReadManifestProviders {

//    static ArrayList<String> arrlist;


    public static ArrayList main(String path, String id_app, Boolean getAll) {
        ArrayList<String> arrlist = new ArrayList<String>();

        try {

            File fXmlFile = new File(path);
            if(fXmlFile.exists() && !fXmlFile.isDirectory()) {
                DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
                DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
                Document doc = dBuilder.parse(fXmlFile);

                doc.getDocumentElement().normalize();

//

                NodeList nList = doc.getElementsByTagName("provider");


                Boolean added = false;
                for (int temp = 0; temp < nList.getLength(); temp++) {
                    Node nNode = nList.item(temp);

                    if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element eElement = (Element) nNode;

                        NodeList children = eElement.getChildNodes();

                        Object exported = eElement.getAttribute("android:exported");
                        Object enabled = eElement.getAttribute("android:enabled");
                        Object permission = eElement.getAttribute("android:permission");

                        Element intent_filter = null;
//
                        Node current_i = null;
                        int count = children.getLength();
                        for (int i = 0; i < count; i++) {
                            current_i = children.item(i);
                            if (current_i.getNodeType() == Node.ELEMENT_NODE) {
                                Element element = (Element) current_i;
                                if (element.getTagName().equals("intent-filter")) {
                                    intent_filter = element;

                                }
                            }
                        }



                        added = false;
                        String ActivityName = eElement.getAttribute("android:name");



                        if (exported.equals("true") && permission.equals("") && (enabled.equals("true") || enabled.equals("")) ) {
                            added = true;
                        }
                        if ((intent_filter != null  && intent_filter.getTagName().equals("intent-filter")) && (exported.equals("true") || exported.equals("")) && (enabled.equals("true") || enabled.equals("")) && permission.equals("")) {
                            added = true;
                        }






                        if (!arrlist.contains(ActivityName) && added.booleanValue()) {
                            if (ActivityName.startsWith(".")) {
                                ActivityName = ActivityName.substring(1);
                                ActivityName = id_app + "." + ActivityName;
                            }
                            ActivityName = ActivityName.replace(".", "/");
                            ActivityName = "/sources/" + ActivityName + ".java";
                            //                                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                            arrlist.add(ActivityName);


                        }
                    }
                }
            }else{
                return arrlist;
            }



        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrlist;

    }

}
