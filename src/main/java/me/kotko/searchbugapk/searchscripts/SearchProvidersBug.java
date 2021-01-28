package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.stmt.LocalClassDeclarationStmt;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ObjectCreationExprMetaModel;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.symbolsolver.javaparsermodel.contexts.MethodCallExprContext;
import me.kotko.searchbugapk.support.*;

import javax.management.RuntimeErrorException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class SearchProvidersBug {
    Boolean parentSearch = false;
    String SearchFunc = "openFile";
    ArrayList<String> CallMethods = new ArrayList<String>();
//    public String MD5(String md5) {
//        try {
//            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
//            byte[] array = md.digest(md5.getBytes());
//            StringBuffer sb = new StringBuffer();
//            for (int i = 0; i < array.length; ++i) {
//                sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1,3));
//            }
//            return sb.toString();
//        } catch (java.security.NoSuchAlgorithmException e) {
//        }
//        return null;
//    }
    public void SetOptionsSearch() {
        this.CallMethods.add("call");
        this.CallMethods.add("query");
        this.CallMethods.add("insert");
        this.CallMethods.add("update");
        this.CallMethods.add("openFile");
//        this.CallMethods.add("openAssetFile");
//        this.CallMethods.add("openAssetFileDescriptor");
//        this.CallMethods.add("openFileDescriptor");
//        this.CallMethods.add("openOutputStream");
//        this.CallMethods.add("openInputStream");
//        this.CallMethods.add("openTypedAssetFileDescriptor");
//        this.CallMethods.add("openTypedAssetFile");
    }
    public SearchProvidersBug(File projectDir, String id_app, ArrayList ActivityList, String desc) {
        SetOptionsSearch();
        try{
            File searchDir = projectDir;
            SaveReportBug.addRow("<div class=\"rowing\">");
            new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
                    if(ActivityList.contains(path)) {
                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                public void visit(MethodDeclaration n, Object arg) {
                                    super.visit(n, arg);
                                        if(CallMethods.contains(n.getNameAsString())){
                                            WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                            String CurrentActivity = WorkActivity.GetCurrentActivity();
                                            String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                            String ParentActivity = "";
                                            String block = n.toString();
                                            String text1 = SearchBug.MD5(path + block);
                                            String text = path + " >>> " + block;
                                            String content = n.toString();
                                            if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                                try {
                                                    SaveReportBug.addRow("<div class=\"rowing__block\">");
                                                    SaveReportBug.addText(id_app, desc);
                                                    new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                    SaveReportBug.addRow("</div>");
                                                } catch (IOException e) {
                                                }
                                            }
                                    }
                                }
                            }.visit(StaticJavaParser.parse(file), null);
                        } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                            if(e.toString().matches("com\\.github\\.javaparser\\.ParseProblemException.*")){
                                System.out.println(path);
                                e.printStackTrace();
                            }
                        }
                    }
            }).explore(searchDir);
            SaveReportBug.addRow("</div>");
        }catch (Exception e){
        }
    }
}
