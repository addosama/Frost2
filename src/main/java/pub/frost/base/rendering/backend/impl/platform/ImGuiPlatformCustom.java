package pub.frost.base.rendering.backend.impl.platform;

import imgui.ImGui;
import imgui.ImGuiIO;
import lombok.RequiredArgsConstructor;
import pub.frost.base.rendering.backend.IImGuiPlatform;
import pub.frost.client.core.FrostCore;

import java.util.function.Consumer;

public class ImGuiPlatformCustom implements IImGuiPlatform {
    private Consumer<ImGuiIO> inputProvider;

    @Override
    @SuppressWarnings("all")
    public boolean init(Object userdata) {
        FrostCore.debugAssert(userdata instanceof Initializer);
        Initializer initializer = (Initializer) userdata;

        ImGui.getIO().setBackendPlatformName(initializer.name);
        inputProvider = initializer.inputProvider;
        return true;
    }

    @Override
    public void newFrame() {
        inputProvider.accept(ImGui.getIO());
    }

    @RequiredArgsConstructor
    public static class Initializer {
        private final String name;
        private final Consumer<ImGuiIO> inputProvider;
    }
}
