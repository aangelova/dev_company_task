package be.kdg.programming3.mycompany.presentation.session;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class SessionHistory {
    private List<String> pageHistory = new LinkedList<>();

    public void addPage(String pageName) {
        pageHistory.add("Visited "+ pageName+ " at " + LocalDateTime.now());
    }

    public List<String> getPageHistory() {
        return pageHistory;
    }
}
