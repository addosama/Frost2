package pub.frost.base.rendering.backend.impl.renderer;

import imgui.ImDrawData;
import loutre.imgui.lwjgl2.ImGuiLWJGL2;
import org.lwjgl.opengl.GL11;
import pub.frost.base.rendering.backend.IImGuiRenderer;

public class ImGuiRendererGL implements IImGuiRenderer {
    private final ImGuiLWJGL2 renderer = new ImGuiLWJGL2();

    @Override
    public boolean init(Object userdata) {
        renderer.init();
        return true;
    }

    @Override
    public void newFrame() {
        renderer.newFrame();
    }

    @Override
    public void renderDrawData(ImDrawData drawData) {
        boolean alphaState = GL11.glGetBoolean(GL11.GL_ALPHA_TEST);
        if (alphaState) GL11.glDisable(GL11.GL_ALPHA_TEST);
        renderer.renderDrawData(drawData);
        if (alphaState) GL11.glEnable(GL11.GL_ALPHA_TEST);
    }
}
