package model;

public record Tool(String toolCode, ToolType toolType, String brand) {

    public Tool {
        if (toolCode == null || toolCode.isBlank()) {
            throw new IllegalArgumentException("Tool code cannot be null or empty");
        }
        if (toolType == null) {
            throw new IllegalArgumentException("Tool type cannot be null");
        }
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be null or empty");
        }
    }
}

