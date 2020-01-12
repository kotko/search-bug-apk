package me.kotko.support;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.google.common.base.Strings;
import me.kotko.examples.ReadManifest;
import me.kotko.searchscripts.SearchWebviewBug;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class SearchBug {
    ArrayList<String> arrlist = new ArrayList<String>();
    public String ManifestFile, id_app, Sources;

    public static void Log(String message){
        System.out.println(message);
    }

    public SearchBug(HashMap<String, String> params){
        this.Sources = params.get("sources");

        String runs = "1";


        if(runs.equals("1")){
            arrlist.add("app-release");
        }else{
            File file = new File(Sources);
            String[] directories = file.list(new FilenameFilter(){
                @Override
                public boolean accept(File current, String name) {
                    return new File(current, name).isDirectory();
                }
            });
            arrlist =  new ArrayList<String>(Arrays.asList(directories));

        }

        for (int counter = 0; counter < arrlist.size(); counter++) {
            String id_app = arrlist.get(counter);
//            System.out.println(Sources+id_app+"/");
            File AppDir = new File(Sources+id_app+"/");
            Search(AppDir, id_app);
        }
//        ArrayList<String> arrlist = new ArrayList<String>();
//
//        arrlist.add("app-release");
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            File AppDir = new File(Sources+id_app+"/");
//            Search(AppDir, id_app);
//
//        }


//        String ManifestFile =





    }


    public static void Search(File projectDir, String id_app) {

        String ManifestFile = projectDir+"/resources/AndroidManifest.xml";
        ArrayList ActivityList = ReadManifest.main(ManifestFile);
//        Log(ActivityList.toString());

        SearchWebviewBug SearchWebview = new SearchWebviewBug(projectDir, id_app, ActivityList);
//
//        System.out.println("APP ID: "+ id_app);

//        System.out.println("Manifest: "+ ManifestApp);
//        System.out.println();
//
//
//        ArrayList ActivityList = ReadManifest.main(ManifestApp);

    }
}
