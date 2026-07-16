package org.example;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class CustomClassLoader extends ClassLoader{

    private final File baseDirectory;

    public CustomClassLoader(File baseDirectory) {
        // Automatically sets the system application classloader as the parent
        super(ClassLoader.getSystemClassLoader());
        this.baseDirectory = baseDirectory;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            // 1. Fetch raw bytecode array from source
            byte[] classBytes = loadClassBytes(name);

            // 2. Convert raw bytes into a JVM Class instance
            return defineClass(name, classBytes, 0, classBytes.length);
        } catch (IOException e) {
            throw new ClassNotFoundException("Could not load class: " + name, e);
        }
    }

    private byte[] loadClassBytes(String className) throws IOException {
        // Convert package notation (com.example.MyClass) to file paths
        String fileName = className.replace('.', File.separatorChar) + ".class";
        File classFile = new File(baseDirectory, fileName);

        try (FileInputStream fis = new FileInputStream(classFile);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }
            return baos.toByteArray();
        }
    }
}
