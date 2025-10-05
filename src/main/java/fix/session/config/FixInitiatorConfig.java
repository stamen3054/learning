package fix.session.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import quickfix.SessionSettings;

import java.util.List;

@Configuration
public class FixInitiatorConfig {
    List<String> settingFiles;
}
