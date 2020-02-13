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
                                    if (element.getTagName().equals("intent-filter")) {
                                        if(!arrlist.contains(ActivityName)){ // && !exported.equals("false")
                                            if(!permission.equals("") || !permission1.equals("")) {
//                                                if(ActivityName.startsWith(".")){
//                                                    ActivityName = ActivityName.substring(1);
//                                                    ActivityName = id_app+"."+ActivityName;
//                                                }
//
//                                                ActivityName = ActivityName.replace(".", "/");
//                                                ActivityName = "/sources/" + ActivityName + ".java";
//                                                arrlist.add(ActivityName + " >> " + authorities);
                                            } else if((!exported.equals("") && exported.equals("true")) || (!exported1.equals("") && exported1.equals("true"))) {
                                                if(ActivityName.startsWith(".")){
                                                    ActivityName = ActivityName.substring(1);
                                                    ActivityName = id_app+"."+ActivityName;
                                                }
                                                ActivityName = ActivityName.replace(".", "/");
                                                ActivityName = "/sources/"+ActivityName+".java";
                                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                                            }else if((!enabled.equals("") && enabled.equals("true")) || (!enabled1.equals("") && enabled1.equals("true"))){
                                                if(ActivityName.startsWith(".")){
                                                    ActivityName = ActivityName.substring(1);
                                                    ActivityName = id_app+"."+ActivityName;
                                                }

                                                ActivityName = ActivityName.replace(".", "/");
                                                ActivityName = "/sources/"+ActivityName+".java";
                                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                                            }else if((!exported.equals("") && exported.equals("false")) || !exported1.equals("") && exported1.equals("false")){

                                            }else{
                                                if(ActivityName.startsWith(".")){
                                                    ActivityName = ActivityName.substring(1);
                                                    ActivityName = id_app+"."+ActivityName;
                                                }
                                                ActivityName = ActivityName.replace(".", "/");
                                                ActivityName = "/sources/"+ActivityName+".java";
                                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                                            }
                                        }
                                    }else{
                                    }
                                }
                            }
                        }
                    }catch (Exception e) {

                    }
                    if(!arrlist.contains(ActivityName)) {
                        if(getAll){
                            if (ActivityName.startsWith(".")) {
                                ActivityName = ActivityName.substring(1);
                                ActivityName = id_app + "." + ActivityName;
                            }
                            ActivityName = ActivityName.replace(".", "/");
                            ActivityName = "/sources/" + ActivityName + ".java";
                            arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                        }else{
                            if(!permission.equals("") || !permission1.equals("")) {
//                                if(ActivityName.startsWith(".")){
//                                    ActivityName = ActivityName.substring(1);
//                                    ActivityName = id_app+"."+ActivityName;
//                                }
//                                ActivityName = ActivityName.replace(".", "/");
//                                ActivityName = "/sources/" + ActivityName + ".java";
//                                arrlist.add(ActivityName + " >> " + authorities);
                            }else if((!exported.equals("") && exported.equals("true")) || (!exported1.equals("") && exported1.equals("true"))) {
                                if(ActivityName.startsWith(".")){
                                    ActivityName = ActivityName.substring(1);
                                    ActivityName = id_app+"."+ActivityName;
                                }
                                ActivityName = ActivityName.replace(".", "/");
                                ActivityName = "/sources/"+ActivityName+".java";
                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                            }else if((!enabled.equals("") && enabled.equals("true")) || (!enabled1.equals("") && enabled1.equals("true"))){
                                if(ActivityName.startsWith(".")){
                                    ActivityName = ActivityName.substring(1);
                                    ActivityName = id_app+"."+ActivityName;
                                }
                                ActivityName = ActivityName.replace(".", "/");
                                ActivityName = "/sources/"+ActivityName+".java";
                                arrlist.add(ActivityName + " >> " + "<span class=\"text-danger\" style=\"user-select:all;\">"+authorities+"</span>");
                            }else if((!exported.equals("") && exported.equals("false")) || !exported1.equals("") && exported1.equals("false")){
                            }else{
                            }
                        }

                    }
                }
            }


        } catch (Exception e) {
//            e.printStackTrace();
        }
        return arrlist;

    }

}
