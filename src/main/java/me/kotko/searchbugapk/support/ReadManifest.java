package me.kotko.searchbugapk.support;


import com.sun.org.apache.xpath.internal.operations.Bool;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ReadManifest {

//    static ArrayList<String> arrlist;



    public static ArrayList main(String path, String id_app, Boolean getAll) {
        ArrayList<String> arrlist = new ArrayList<String>();

        try {

            File fXmlFile = new File(path);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(fXmlFile);

            doc.getDocumentElement().normalize();

//

            NodeList nList = doc.getElementsByTagName("activity");


            Boolean added = false;
            for (int temp = 0; temp < nList.getLength(); temp++) {
                Node nNode = nList.item(temp);

                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;

                    NodeList children = eElement.getChildNodes();

                    Object exported = eElement.getAttribute("android:exported");
                    Object enabled = eElement.getAttribute("android:enabled");
                    Object permission = eElement.getAttribute("android:permission");

                    Node current_i = null;
                    current_i = children.item(1);
                    Element intent_filter = null;
                    if (current_i != null) {
                        intent_filter = (Element) current_i;
                    }
                    added = false;
                    String ActivityName = eElement.getAttribute("android:name");

                    if (enabled.equals("true")) {
                        added = true;
                    }
                    if (permission.equals("")) {
                        added = true;
                    }
                    if (enabled.equals("")) {
                        added = true;
                    }
                    if (intent_filter == null) {
                        added = false;
                    }
                    if (permission.equals("")) {
                        added = true;
                    }
                    if (exported.equals("false")) {
                        added = false;
                    }
                    if (exported.equals("")) {
                        added = false;
                    }
                    if (enabled.equals("false")) {
                        added = false;
                    }
                    if (intent_filter != null  && intent_filter.getTagName().equals("intent-filter")) {
                        added = true;
                    }


                    if (exported.equals("true")) {
                        added = true;
                    }
                    if (!permission.equals("")) {
                        added = false;
                    }

                    if (permission.equals("") && exported.equals("") && (enabled.equals("") || enabled.equals("")) && intent_filter != null  && intent_filter.getTagName().equals("intent-filter")) {
                        added = true;
                    }

                    if(exported.equals("true") && permission.equals("") && (enabled.equals("true") || enabled.equals(""))) {
                        added = true;
                    }
                    if(exported.equals("true") && permission.equals("") && intent_filter != null  && intent_filter.getTagName().equals("intent-filter")) {
                        added = true;
                    }
                    if((enabled.equals("true") && permission.equals("")) && (exported.equals("true") || (intent_filter != null  && intent_filter.getTagName().equals("intent-filter")))) {
                        added = true;
                    }
                    if(intent_filter != null  && intent_filter.getTagName().equals("intent-filter") && (exported.equals("true") || exported.equals("")) && permission.equals("") && (enabled.equals("") || enabled.equals("true"))) {
                        added = true;
                    }
                    if(intent_filter == null && exported.equals("true") && permission.equals("") && (enabled.equals("") || enabled.equals("true"))) {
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


        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrlist;

    }

}

