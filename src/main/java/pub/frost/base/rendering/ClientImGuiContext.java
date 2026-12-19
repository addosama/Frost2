package pub.frost.base.rendering;

import imgui.ImFontAtlas;
import imgui.ImGui;
import imgui.internal.ImGuiContext;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.lwjgl.opengl.GL11;
import pub.frost.base.rendering.backend.IImGuiPlatform;
import pub.frost.base.rendering.backend.IImGuiRenderer;

@Getter
@RequiredArgsConstructor
public class ClientImGuiContext {
    private final ImGuiContext context;

    private final IImGuiPlatform platform;
    private final IImGuiRenderer renderer;

    public ClientImGuiContext(ImFontAtlas fontAtlas, IImGuiPlatform platform, IImGuiRenderer renderer) {
        this(ImGui.createContext(fontAtlas), platform, renderer);
    }

    public ClientImGuiContext(IImGuiPlatform platform, IImGuiRenderer renderer) {
        this(ImGui.createContext(), platform, renderer);
    }

    public boolean init(Object platformUserdata, Object rendererUserdata) {
        return platform.init(platformUserdata) && renderer.init(rendererUserdata);
    }

    public void newFrame() {
        switchContext();
        renderer.newFrame();
        platform.newFrame();
        ImGui.newFrame();
    }

    public void render() {
        switchContext();
        ImGui.render();
        renderer.renderDrawData(ImGui.getDrawData());
    }

    public void switchContext() {
        ImGui.setCurrentContext(context);
    }
}
