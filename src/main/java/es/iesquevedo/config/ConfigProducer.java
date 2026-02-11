package es.iesquevedo.config;

import es.iesquevedo.dao.JsonSocioDao;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;

import java.nio.file.Path;

@ApplicationScoped
public class ConfigProducer {
    @Produces
    @Named("constructorSocios")
    public String produceJsonSocioDao(){
        String path = System.getProperty("socios.file","socios.json");
   return path;
    }
}
