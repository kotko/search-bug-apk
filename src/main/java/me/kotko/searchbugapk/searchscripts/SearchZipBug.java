package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class SearchZipBug {
    Boolean parentSearch = false;
    Boolean withoutParentSearch = false;
    ArrayList<String> CallMethods = new ArrayList<String>();
    ArrayList<String> CallObjects = new ArrayList<String>();
    ArrayList<String> excludeFields = new ArrayList<String>();
    //    String excludeFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();





    public void SetOptionsSearch(){
        this.CallMethods.add("fromjson");
        this.CallMethods.add("writeToFile");
        this.CallObjects.add("File");


//        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
    }

    public SearchZipBug(File projectDir, String id_app){
        SetOptionsSearch();

        File searchDir = projectDir;

//        List<String> myList = new ArrayList<String>(Arrays.asList(id_app.split("\\.")));
//        String firstFolder = myList.get(0);
//        searchDir = new File(projectDir.getPath()+"/sources/"+firstFolder+"/");

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
//                                public void visit(ObjectCreationExpr n, Object arg) {
                                public void visit(MethodCallExpr n, Object arg) {
                                    super.visit(n, arg);
//                                    System.out.println("sss");
//                                    if(n.getTypeAsString().equals("getEntry")){
                                    if(n.getNameAsString().equals("getEntry") || n.getNameAsString().equals("entries")){
//                                    if (n.getNameAsString().equals("write") || n.getNameAsString().equals("writeToFile")) {
//                                    if (n.getNameAsString().equals("FileInputStream")) {
                                        String foundtext = n.toString();

                                        String content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();

                                        String text = path + " >>> " + "<b>new Zip is:</b> <span style=\"user-select: all;\" class=\"text-danger\">" + foundtext + "</span>";
                                        String text1 = SearchBug.MD5(text);
                                        if (!SaveReportBug.existInFile(text1)) {
                                            try {
                                                new SaveReportBug(content, text1, text, "", path, id_app, "", "");
                                            } catch (IOException e) {
                                                //                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                }
                            }.visit(StaticJavaParser.parse(file), null);
                        } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                            //                        e.printStackTrace();
                        }
            }catch (NullPointerException e){

            }

        }).explore(searchDir);
    }
}
