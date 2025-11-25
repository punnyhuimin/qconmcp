package dev.huimin.qconmcp.tools;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

// use `npx @modelcontextprotocol/inspector` to run the UI to see what contexts are available
// stdinout works well if you are working in your own machine
// if you need it to be public, you need to have an mcp server

@Component
public class QConTools {
    // this comes with /mcp

    @McpTool(name="qcon-attendees", description="I will tell you who is attending Dan Vega's workshop in QCon 2025")
    public List<String> getWorkshopAttendees(@McpToolParam boolean isAttending) { // Can take in params
        return List.of("Jan", "Apr", "Hui");
    }

}
