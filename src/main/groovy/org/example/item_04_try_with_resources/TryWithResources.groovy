package org.example.item_04_try_with_resources

import java.nio.charset.Charset
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths

class TryWithResources {

    def static final PATH_TO_FILE = "src/main/resources/arquivo-texto.txt"

    static void main(String[] args) {


        //com java
        System.out.println("Com Java: ")
        Path file = Paths.get(PATH_TO_FILE);
        Charset charset = Charset.forName("UTF-8");
        try (BufferedReader reader = Files.newBufferedReader(file, charset)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // com groovy
        println ""
        println "Com Groovy:"
        new File(PATH_TO_FILE).eachLine ('UTF-8') {
            println it
        }
    }
}
