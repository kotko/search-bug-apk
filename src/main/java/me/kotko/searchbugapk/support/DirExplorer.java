package me.kotko.searchbugapk.support;

import java.io.File;

public class DirExplorer {


    public interface FileHandler {
        void handle(int level, String path, File file);
    }

    public interface Filter {
        boolean interested(int level, String path, File file);
    }

    private FileHandler fileHandler;
    private Filter filter;

    public DirExplorer(Filter filter, FileHandler fileHandler) {
        this.filter = filter;
        this.fileHandler = fileHandler;
    }

    public void explore(File root) {
        explore(0, "", root);
    }

    private void explore(int level, String path, File file) {

//        if(!path.matches("/sources/com/mintegral/.*") && !path.matches("/sources/com/google/.*") && !path.matches("/sources/com/google/firebase/.*") && !path.matches("/sources/com/facebook/.*") && !path.matches("/sources/com/google/android/.*") && !path.matches("/sources/org/w3c/.*") && !path.matches("/resources/.*") && !path.matches("/sources/javatests/.*") && !path.matches("^/sources/org/python/.*") &&  !path.matches("/sources/retrofit2/.*") && !path.matches("/sources/javax/.*") && !path.matches(".*/sources/kotlin.*") && !path.matches(".*/sources/okhttp.*") ) {



        if(!path.matches("/sources/androidx/.*") && !path.matches("/sources/com/androidx/.*") && !path.matches("/sources/com/mintegral/.*") && !path.matches("/sources/com/google/.*") && !path.matches("/sources/com/google/firebase/.*") && !path.matches("/sources/com/facebook/.*") && !path.matches("/sources/com/google/android/.*") && !path.matches("/sources/org/w3c/.*") && !path.matches("/resources/.*") && !path.matches("/sources/javatests/.*") && !path.matches("^/sources/org/python/.*") &&  !path.matches("/sources/retrofit2/.*") && !path.matches("/sources/javax/.*") && !path.matches("/sources/kotlin.*") && !path.matches("/sources/okhttp.*") ) {
//        if() {
//            System.out.println(path);
            if (file.isDirectory()) {
                for (File child : file.listFiles()) {
                    explore(level + 1, path + "/" + child.getName(), child);
                }
            } else {
                if (filter.interested(level, path, file)) {
                    fileHandler.handle(level, path, file);
                }
            }
        }
    }

}
