package pub.frost.base.rendering.backend;

import imgui.ImDrawData;

public interface IImGuiRenderer {
    boolean init(Object userdata);
    void newFrame();
    void renderDrawData(ImDrawData drawData);
}
