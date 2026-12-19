package pub.frost.base.rendering;

import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.callback.ImStrConsumer;
import imgui.callback.ImStrSupplier;
import lombok.Getter;
import pub.frost.base.event.impl.events.EventPostRender;
import pub.frost.base.event.impl.events.EventRender2D;
import pub.frost.base.rendering.backend.impl.platform.ImGuiPlatformCustom;
import pub.frost.base.rendering.backend.impl.renderer.ImGuiRendererGL;
import pub.frost.base.rendering.input.InputProviderMinecraft;
import pub.frost.client.core.FrostCore;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.util.function.Consumer;

public class ClientRenderContext {
    @Getter
    private static final ClientRenderContext instance = new ClientRenderContext();

    private ClientImGuiContext coreCtx = null;
    private ClientImGuiContext screenCtx = null;
    private InputProviderMinecraft inputProvider = null;

    private boolean initialized = false;
    public void initialize() {
        if (initialized) return;

        coreCtx = new ClientImGuiContext(new ImGuiPlatformCustom(), new ImGuiRendererGL());
        screenCtx = new ClientImGuiContext(ImGui.getIO().getFonts(), new ImGuiPlatformCustom(), coreCtx.getRenderer());

        inputProvider = new InputProviderMinecraft();

        coreCtx.init(new ImGuiPlatformCustom.Initializer("lwjgl2", inputProvider), null);
        screenCtx.init(new ImGuiPlatformCustom.Initializer("lwjgl2", inputProvider), null);

//        String iniName;
        for (char switched = 0; switched <= 1; switched++) {
            if (switched == 0) {
                coreCtx.switchContext();
//                iniName = "overlay.ini";
            } else {
                screenCtx.switchContext();
//                iniName = "screen.ini";
            }
            ImGui.getIO().getFonts().setFreeTypeRenderer(true);
//            todo  下面这行代码在第二次设置会导致崩溃 不知道为什么
//            ImGui.getIO().setIniFilename(FrostCore.getClientDir().resolve(iniName).toAbsolutePath().toString());
            ImGui.getIO().setIniFilename(null);


            ImGui.getIO().setGetClipboardTextFn(new ImStrSupplier() {
                final Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                @Override
                public String get() {
                    Transferable data = clipboard.getContents(null);
                    if (data != null) {
                        if (data.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                            try {
                                return  (String) data.getTransferData(DataFlavor.stringFlavor);
                            } catch (Exception ignored) {}
                        }
                    }
                    return null;
                }
            });
            ImGui.getIO().setSetClipboardTextFn(new ImStrConsumer() {
                final Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                @Override
                public void accept(String str) {
                    clipboard.setContents(new StringSelection(str), null);
                }
            });

            ImGui.getStyle().setAntiAliasedFill(true);
            ImGui.getStyle().setAntiAliasedLines(true);
            ImGui.getStyle().setAntiAliasedLinesUseTex(true);
            ImGui.getStyle().setDisplayWindowPadding(0, 0);
        }

        new FontManager();

        initialized = true;
    }

    public void startFrame(ClientImGuiContext ctx) {
        ctx.switchContext();
        ctx.newFrame();
    }
    public void endFrame(ClientImGuiContext ctx) {
        ctx.switchContext();
        ctx.render();
    }

    public static void drawOverlay(float tickDelta) {
        instance.startFrame(instance.coreCtx);
        FrostCore.getEventBus().call(new EventRender2D(tickDelta));
        instance.endFrame(instance.coreCtx);
    }

    public static void drawScreen(float tickDelta) {
        if (!instance.initialized) instance.initialize();
        instance.screenCtx.switchContext();
        instance.startFrame(instance.coreCtx);
        FrostCore.getEventBus().call(new EventPostRender(tickDelta));
        instance.endFrame(instance.coreCtx);
        instance.inputProvider.tick();
    }
}
