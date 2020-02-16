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
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(fXmlFile);

            doc.getDocumentElement().normalize();

//            System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

//            NodeList nList = doc.getElementsByTagName("activity");
//            NodeList nList2 = doc.getElementsByTagName("service");
//            NodeList nList3 = doc.getElementsByTagName("receiver");
            NodeList nList = doc.getElementsByTagName("provider");


            for (int temp = 0; temp < nList.getLength(); temp++) {
                Node nNode = nList.item(temp);

                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;

                    NodeList children = eElement.getChildNodes();
                    Object exported = eElement.getAttribute("android:exported");
                    Object exported1 = eElement.getAttribute("exported");
                    Object enabled = eElement.getAttribute("android:enabled");
                    Object enabled1 = eElement.getAttribute("android:enabled");
                    Object permission = eElement.getAttribute("android:permission");
                    Object permission1 = eElement.getAttribute("android:permission");

                    String ActivityName = eElement.getAttribute("android:name");
                    String authorities = eElement.getAttribute("android:authorities");

                    try {

                        Node current = null;
                        int count = children.getLength();
                        for (int i = 0; i < count; i++) {
                            current = children.item(i);
                            if (current.getNodeType() == Node.ELEMENT_NODE) {
                                Element element = (Element) current;
                                if(getAll){
                                    if(!arrlist.contains(ActivityName)) {
                                        if (ActivityName.startsWith(".")) {
                                            ActivityName = ActivityName.substring(1);
                                            ActivityName = id_app + "." + ActivityName;
                                        }
                                        ActivityName = ActivityName.replace(".", "/");
                                        ActivityName = "/sources/" + ActivityName + ".java";
                                        arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                                    }
                                }else{

                                    Boolean added = false;
                                    if (element.getTagName().equals("intent-filter")) {
                                        added = true;
                                    }
                                    if(enabled.equals("")){
                                        added = true;
                                    }
                                    if(enabled.equals("true")) {
                                        added = true;
                                    }
                                    if(permission.equals("")){
                                        added = true;
                                    }
                                    if(exported.equals("false")) {
                                        added = false;
                                    }
                                    if(!permission.equals("")){
                                        added = false;
                                    }
                                    if(enabled.equals("false")) {
                                        added = false;
                                    }

                                    if(!arrlist.contains(ActivityName) && added.booleanValue()){
                                        if(ActivityName.startsWith(".")){
                                            ActivityName = ActivityName.substring(1);
                                            ActivityName = id_app+"."+ActivityName;
                                        }
                                        ActivityName = ActivityName.replace(".", "/");
                                        ActivityName = "/sources/"+ActivityName+".java";
                                        arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");

                                    }


                                }
                            }
                        }
                    }catch (Exception e) {

                    }
                }
            }


        } catch (Exception e) {
//            e.printStackTrace();
        }
        return arrlist;

    }

}
