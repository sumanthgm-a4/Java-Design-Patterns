public class ConfigManager {

    private static final ConfigManager INSTANCE = new ConfigManager();

    private ConfigManager() {System.out.println("Instance created");}

    public static ConfigManager getInstance() {
        return INSTANCE;
    }
}