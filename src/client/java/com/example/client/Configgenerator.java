package com.example.client;

import com.google.gson.Gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Logger;

public class Configgenerator {
    private static final File file = new File("config/MCAPIClient.json");
    public static com.example.client.Config InitializeConfig() {
        Gson gson = new Gson();
        Logger logger = Logger.getLogger(Configgenerator.class.getName());
        if(!(file.exists())){
            try{
                file.getParentFile().mkdirs();
                Config defaultConfig = new Config();
                FileWriter writer = new FileWriter(file);
                gson.toJson(defaultConfig, writer);
                writer.close();
                logger.info("Config File Not Found, Created New One");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        try {
            FileReader reader = new FileReader(file);
            Config config = gson.fromJson(reader, Config.class);
            reader.close();
            return config;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }
    }

