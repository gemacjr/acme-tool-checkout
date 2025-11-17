package service;

import model.Tool;
import model.ToolType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ToolInventory {
    private static final ToolInventory INSTANCE = new ToolInventory();
    private final Map<String, Tool> tools;

    private ToolInventory() {
        tools = new HashMap<>();
        initializeTools();
    }

    public static ToolInventory getInstance() {
        return INSTANCE;
    }

    private void initializeTools() {
        addTool(new Tool("CHNS", ToolType.CHAINSAW, "Stihl"));
        addTool(new Tool("LADW", ToolType.LADDER, "Werner"));
        addTool(new Tool("JAKD", ToolType.JACKHAMMER, "DeWalt"));
        addTool(new Tool("JAKR", ToolType.JACKHAMMER, "Ridgid"));
    }

    private void addTool(Tool tool) {
        tools.put(tool.toolCode(), tool);
    }

    public Optional<Tool> getTool(String toolCode) {
        return Optional.ofNullable(tools.get(toolCode));
    }
}
