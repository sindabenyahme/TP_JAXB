package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import mypackage.NuageType;
import mypackage.Nuages;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        try {
            JAXBContext cont = JAXBContext.newInstance(Nuages.class);
            Unmarshaller u = cont.createUnmarshaller();
            Nuages nuages = (Nuages) u.unmarshal(new File("src/main/java/org/example/nuages.xml"));
            for (NuageType nuage : nuages.getNuage()) {
                System.out.println(nuage.getNom() + " - Hydrometeore: " + nuage.isHydrometeore());
            }
            Marshaller m = cont.createMarshaller();
            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            m.marshal(nuages, new File("src/main/java/nuages2.xml"));
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Files.write(Paths.get("src/main/java/nuages2.json"), gson.toJson(nuages).getBytes());


            Photo photo = new Photo();
            photo.setNom("examplePhoto");
            photo.setDate(new Date());
            photo.setQualite(85);

            JAXBContext photoContext = JAXBContext.newInstance(Photo.class);
            Marshaller photoMarshaller = photoContext.createMarshaller();
            photoMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            photoMarshaller.marshal(photo, new File("src/main/java/org/example/photo.xml"));


            Photo photo2 = new Photo();
            photo2.setNom("anotherPhoto");
            photo2.setDate(new Date());
            photo2.setQualite(90);


            Photos photosList = new Photos();
            photosList.getPhotos().add(photo);
            photosList.getPhotos().add(photo2);


            JAXBContext photosContext = JAXBContext.newInstance(Photos.class);
            Marshaller photosMarshaller = photosContext.createMarshaller();
            photosMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            photosMarshaller.marshal(photosList, new File("src/main/java/org/example/photos.xml"));
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}