package org.java.nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class FileCopyDeleteMove {

    public static void main(String[] args) {

        //Current directory
        System.out.println(System.getProperty("user.dir"));

        Path source = Path.of("nio\\source.txt");
        Path target = Paths.get("nio\\target.txt");
        Path target2 = Paths.get("nio\\target2.txt");

        try {
            Files.createDirectories(Paths.get("nio"));
            if (Files.exists(source)) {
                // If source and target were directories then this woud be a 'shallow' copy i.e. the files and
                // sub-directories within the directory are not copied. We will perform a 'deep' copy,
                // where the hole tree is copied with streams later.
                Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING); // No exception
                Files.move(target, target2, StandardCopyOption.REPLACE_EXISTING); // Now we have source and target2
                                                                                  // files
            } else {
                Files.createFile(source);   // crate source file
                Files.copy(source, target); // now we have source and target files
                Files.move(target, target2);// now we have source and target2 files
                Files.delete(target2);      // only the source file left
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
