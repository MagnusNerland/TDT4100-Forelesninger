package forelesning.uke08.i_fjor.FI_lambda.folder;

public class File {
    private String name;
    private Folder parent;

    public File(String name, Folder parent) {
        if (parent == null) {
            throw new IllegalArgumentException("En fil må bo i en mappe");
        }
        this.name = name;
        this.setParent(parent);
        parent.addFile(this);
    }

    public void setParent(Folder parent) {
        this.parent = parent;
    }

    @Override
    public String toString() {
        return parent + name;
    }

    public void move(Folder destination) {
        // oppdatere gammel parent
        // oppdatere meg selv
        // oppdatere ny parent
        parent.removeFile(this);
        destination.addFile(this);
        this.setParent(destination);
    }

    public String getName() {
        return name;
    }
    
    public static void main(String[] args) {
        // En fil MÅ bo i en mappe, så det virker ikke med null, jamfør konstruktør.
        File f = new File("filnavn.txt", new Folder("mappe", null));
        System.out.println(f); // File.toString setter sammen toString til mappen med sin egen.
    }
}
