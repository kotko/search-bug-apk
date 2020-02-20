package me.kotko.searchbugapk.support;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class SearchInNextLevel {
    String path;
    File projectDir;
    String id_app;
    ArrayList ActivityList;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public  SearchInNextLevel(File projectDir, String path, String id_app, ArrayList ActivityList){
        this.projectDir = projectDir;
        this.path = path;
        this.id_app = id_app;
        this.ActivityList = ActivityList;
    }

    public ArrayList getFilesList(){
        File currentFile = new File(projectDir+path);
//        System.out.println(currentFile);
//        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

//            if(ActivityList.contains(path)) {
                try {
                    new VoidVisitorAdapter<Object>() {
                        @Override
                        public void visit(ImportDeclaration n, Object arg) {
                            super.visit(n, arg);


//                            if(!n.getNameAsString().matches(".*"+id_app+"/sources/android/.*")) {

//                            }
                            String act = n.getNameAsString();
                            if(!act.startsWith("android.") && !act.startsWith("java.") && !act.startsWith("javax.")){

                                act = act.replace(".", "/");

                                String libPath = "/sources/"+act;
                                libPath = libPath.replace(".", "/")+".java";

//

                                String paths = path;
                                if(!NextLevelList.contains(libPath)) {
                                    NextLevelList.add(libPath);
                                }
                            }
//                            act = act.replace("import ", "");
//                            act = act.replace(";", "");
//                            act = act.replace(" ", "");
//                            act = act.replace("\n", "");



                        }
                    }.visit(StaticJavaParser.parse(currentFile), null);

                } catch (FileNotFoundException | NullPointerException | ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
//                    new RuntimeException(e);

                }
//            }
//        }).explore(projectDir);

        return NextLevelList;
    }
}
