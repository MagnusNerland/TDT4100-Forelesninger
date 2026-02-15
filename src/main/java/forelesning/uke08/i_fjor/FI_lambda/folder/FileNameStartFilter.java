package forelesning.uke08.i_fjor.FI_lambda.folder;

import java.util.function.Predicate;

public class FileNameStartFilter implements Predicate<File> {

    @Override
    public boolean test(File f) {
        return f.getName().startsWith("a");
    }
    
}
