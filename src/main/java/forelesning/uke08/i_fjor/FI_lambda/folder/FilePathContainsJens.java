package forelesning.uke08.i_fjor.FI_lambda.folder;

import java.util.function.Predicate;

public class FilePathContainsJens implements Predicate<File> {

    @Override
    public boolean test(File t) {
        return t.toString().contains("jens");
    }
    
}
