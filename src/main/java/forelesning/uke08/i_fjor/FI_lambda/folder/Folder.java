package forelesning.uke08.i_fjor.FI_lambda.folder;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Folder implements Iterable<Folder> {

    private String name;
    private Folder parent;

    ArrayList<File> files = new ArrayList<>();
    ArrayList<Folder> folders = new ArrayList<>();

    public void addFolder(Folder folder) {
        if (!folders.contains(folder))
            folders.add(folder);
    }

    public void addFile(File file) {
        if (!files.contains(file))
            files.add(file);
    }

    public void removeFolder(Folder folder) {
        folders.remove(folder);
    }

    public void removeFile(File file) {
        files.remove(file);
    }
    // Hva skal vi ha for noe spennende her?!

    public void printTree() {
        System.out.println(this);
        for (Folder folder : folders) {
            folder.printTree();
        }
        for (File file : files) {
            System.out.println(file);
        }
    }

    public Folder(String name, Folder folder) {
        this.name = name;
        this.parent = folder;
        if (parent != null)
            parent.addFolder(this);
    }

    public String getName() {
        return name;
    }

    public Folder getParent() {
        return parent;
    }

    public void setParent(Folder parent) {
        this.parent = parent;
    }

    @Override
    public String toString() {
        if (this.parent == null)
            return "/" + this.getName() + "/";
        return this.parent.toString() + this.getName() + "/";

        // List<String> tmp = new ArrayList<>();
        // Folder p = this;
        // while (p != null){
        // tmp.add(p.getName());
        // p = p.getParent();
        // }
        // tmp = tmp.reversed();
        // return "/" + String.join("/", tmp)+"/";
    }

    private boolean contains2(Folder destination) {
        if (destination == null)
            return false;
        System.out.println("contains2: sjekker " + this.name + " mot " + destination.getName());
        if (this == destination)
            return true;
        return this.contains2(destination.getParent());
    }

    private boolean contains(Folder destination) {
        System.out.println("contains: sjekker " + this.name + " mot " + destination.getName());
        if (this == destination)
            return true;
        for (Folder folder : folders) {
            if (folder.contains(destination))
                return true;
        }
        return false;
    }

    public void move(Folder destination) {
        if (contains2(destination)) {
            System.out.println("ikke loopie her.");
            return;
        }
        if (parent != null)
            parent.removeFolder(this);
        this.parent = destination;
        destination.addFolder(this);
    }

    public File findFirstFile(String pattern) {
        for (File file : files) {
            if (file.getName().contains(pattern))
                return file;
        }
        for (Folder folder : folders) {
            File f = folder.findFirstFile(pattern);
            if (f != null)
                return f;
        }
        return null;
    }

    public Object findFirstFileOrFolder(String pattern) {
        if (this.getName().contains(pattern))
            return this;
        for (File file : files) {
            if (file.getName().contains(pattern))
                return file;
        }
        for (Folder folder : folders) {
            Object o = folder.findFirstFileOrFolder(pattern);
            if (o != null)
                return o;
        }
        return null;

    }
    
        public ArrayList<Object> findAllFilesOrFolders(String pattern) {
            ArrayList<Object> found = new ArrayList<>();
            findAllFilesOrFolders(pattern, found);
            return found;
        }
    
        private void findAllFilesOrFolders(String pattern, ArrayList<Object> found) {
            if (this.getName().contains(pattern))
                found.add(this);
            for (File file : files) {
                if (file.getName().contains(pattern))
                    found.add(file);
            }
            for (Folder folder : folders) {
                folder.findAllFilesOrFolders(pattern, found);
            }
        }
    
        private void findAllFiles(String pattern, ArrayList<File> foundFiles) {
            for (File file : files) {
                if (file.getName().contains(pattern))
                    foundFiles.add(file);
            }
            for (Folder folder : folders) {
                folder.findAllFiles(pattern, foundFiles);
            }    
        }

        public ArrayList<File> findAllFiles(String pattern) {
            ArrayList<File> foundFiles = new ArrayList<>();
            findAllFiles(pattern, foundFiles);
            return foundFiles;
        }




    public static void main(String[] args) {
        Folder home = new Folder("home", null);
        Folder borgeh = new Folder("borgeh", home);
        Folder jens = new Folder("jens", home);
        Folder hemmelig = new Folder("hemmelig", jens);
        File fil = new File("test.fil", hemmelig);
        File fil2 = new File("another_secret.fil", jens);

        for (int i = 0; i < 10; i++) {
            Folder tmp = new Folder("Folder" + i, borgeh); // Denne var home på forelesning.
            for (int j = 0; j < 10; j++) {
                Folder tmp2 = new Folder("subfolder" + j, tmp);
                tmp2.addFile(new File("File_" + i + "_" + j + ".txt", tmp2));
            }
        }

        /* Folder har implementert Iterable<Folder>, og den vil gå rekursivt 
         * gjennom alle undermapper og undermappers undermapper. Metodene følger under!
        */

        System.out.println("La oss bruke at Folder implementerer Iterable<Folder>:");
        System.out.println("Spam");
        // for (Folder folder : home) {
        //     System.out.println("Mappe: "+folder);
        // }
        
        System.out.println("La oss bruke predikater:");

        // Vi kan bruke et predikat som sjekker om FilePath inneholder Jens:
        // System.out.println(home.findAllFiles(new FilePathContainsJens()));

        // Vi kan bruke et ekstern predikat til å liste alle filer med lengde minst 11: 
        // home.findAllFiles(new FileNameLengthFilter(11)).forEach(f -> System.out.println("Lengde 11: "+f));

        // Vi kan bruke et annet til å liste filer som starter med a:
        // System.out.println(home.findAllFiles(new FileNameStartFilter()));

        // La oss gjøre dette med en anonym. indre klasse:
        // System.out.println(home.findAllFiles(new Predicate<File>() {

        //     @Override
        //     public boolean test(File f) {
        //         return f.getName().startsWith("a");
        //     }            
        // }));

        // Det ble for surrete, hva med en lambda for akkurat det samme:
        home.findAllFiles((f) -> f.getName().startsWith("File_2")).forEach(
            System.out::println);
    }

    private void findAllFiles(Predicate<File> pred, ArrayList<File> foundFiles) {
        for (File file : files) {
            if (pred.test(file))
            foundFiles.add(file);
        }
        for (Folder folder : folders) {
            folder.findAllFiles(pred, foundFiles);
        }
    }

    public ArrayList<File> findAllFiles(Predicate<File> pred) {
        ArrayList<File> foundFiles = new ArrayList<>();
        findAllFiles(pred, foundFiles);
        return foundFiles;
    }
    
    private void addAllSubFolders(Folder folder, List<Folder> allFolders) {
        for (Folder subFolder : folder.folders) {
            allFolders.add(subFolder);
            addAllSubFolders(subFolder, allFolders);
        }
    }

    @Override
    public Iterator<Folder> iterator() {
        List<Folder> allFolders = new ArrayList<>();
        addAllSubFolders(this, allFolders);
        return allFolders.iterator();
    }
}
