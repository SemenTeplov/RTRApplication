import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import core.BludBourne;

public class AppLauncher {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();

        config.setTitle("BludBourne");
        config.setWindowedMode(800, 600);

        Application app = new Lwjgl3Application(new BludBourne(), config);
        Gdx.app.setLogLevel(Application.LOG_DEBUG);
    }
}
