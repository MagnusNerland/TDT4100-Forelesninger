package forelesning.uke08.i_fjor.FI_lambda.folder;

import java.util.function.Predicate;

public class FileNameLengthFilter implements Predicate<File> {

    int length;

    public FileNameLengthFilter(int length) {
        this.length = length;
    }

    @Override
    public boolean test(File f) {
        return f.getName().length() > this.length;
    }
    
}
