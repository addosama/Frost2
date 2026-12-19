package pub.frost.base.rendering.input;

import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.flag.ImGuiKey;
import imgui.flag.ImGuiMouseButton;
import lombok.RequiredArgsConstructor;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import pub.frost.base.input.api.InputListener;
import pub.frost.client.core.FrostCore;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.Consumer;

public class InputProviderMinecraft implements Consumer<ImGuiIO>, InputListener {
    @RequiredArgsConstructor
    private static class KeyInput {
        final int key;
        final boolean state;
    }
    
    private final Deque<Character> inputChars = new ArrayDeque<>();
    private final Deque<KeyInput> inputKeys = new ArrayDeque<>();
    private final float[] mouseScrolls = new float[1];
    private final boolean[] mouseButtons = new boolean[ImGuiMouseButton.COUNT];
    
    public InputProviderMinecraft() {
        FrostCore.getInputManager().register(this);
    }

    public static int keyToImGuiKey(final int key) {
        switch (key) {
            case Keyboard.KEY_TAB:
                return ImGuiKey.Tab;
            case Keyboard.KEY_LEFT:
                return ImGuiKey.LeftArrow;
            case Keyboard.KEY_RIGHT:
                return ImGuiKey.RightArrow;
            case Keyboard.KEY_UP:
                return ImGuiKey.UpArrow;
            case Keyboard.KEY_DOWN:
                return ImGuiKey.DownArrow;
            case Keyboard.KEY_PRIOR:
                return ImGuiKey.PageUp;
            case Keyboard.KEY_NEXT:
                return ImGuiKey.PageDown;
            case Keyboard.KEY_HOME:
                return ImGuiKey.Home;
            case Keyboard.KEY_END:
                return ImGuiKey.End;
            case Keyboard.KEY_INSERT:
                return ImGuiKey.Insert;
            case Keyboard.KEY_DELETE:
                return ImGuiKey.Delete;
            case Keyboard.KEY_BACK:
                return ImGuiKey.Backspace;
            case Keyboard.KEY_SPACE:
                return ImGuiKey.Space;
            case Keyboard.KEY_RETURN:
                return ImGuiKey.Enter;
            case Keyboard.KEY_ESCAPE:
                return ImGuiKey.Escape;
            case Keyboard.KEY_LCONTROL:
                return ImGuiKey.LeftCtrl;
            case Keyboard.KEY_RCONTROL:
                return ImGuiKey.RightCtrl;
            case Keyboard.KEY_LSHIFT:
                return ImGuiKey.LeftShift;
            case Keyboard.KEY_RSHIFT:
                return ImGuiKey.RightShift;
            case Keyboard.KEY_LMENU:
                return ImGuiKey.LeftAlt;
            case Keyboard.KEY_RMENU:
                return ImGuiKey.RightAlt;
            case Keyboard.KEY_LMETA:
                return ImGuiKey.LeftSuper;
            case Keyboard.KEY_RMETA:
                return ImGuiKey.RightSuper;
            case Keyboard.KEY_NUMPADENTER:
                return ImGuiKey.KeypadEnter;
            case Keyboard.KEY_0:
                return ImGuiKey._0;
            case Keyboard.KEY_1:
                return ImGuiKey._1;
            case Keyboard.KEY_2:
                return ImGuiKey._2;
            case Keyboard.KEY_3:
                return ImGuiKey._3;
            case Keyboard.KEY_4:
                return ImGuiKey._4;
            case Keyboard.KEY_5:
                return ImGuiKey._5;
            case Keyboard.KEY_6:
                return ImGuiKey._6;
            case Keyboard.KEY_7:
                return ImGuiKey._7;
            case Keyboard.KEY_8:
                return ImGuiKey._8;
            case Keyboard.KEY_9:
                return ImGuiKey._9;
            case Keyboard.KEY_A:
                return ImGuiKey.A;
            case Keyboard.KEY_B:
                return ImGuiKey.B;
            case Keyboard.KEY_C:
                return ImGuiKey.C;
            case Keyboard.KEY_D:
                return ImGuiKey.D;
            case Keyboard.KEY_E:
                return ImGuiKey.E;
            case Keyboard.KEY_F:
                return ImGuiKey.F;
            case Keyboard.KEY_G:
                return ImGuiKey.G;
            case Keyboard.KEY_H:
                return ImGuiKey.H;
            case Keyboard.KEY_I:
                return ImGuiKey.I;
            case Keyboard.KEY_J:
                return ImGuiKey.J;
            case Keyboard.KEY_K:
                return ImGuiKey.K;
            case Keyboard.KEY_L:
                return ImGuiKey.L;
            case Keyboard.KEY_M:
                return ImGuiKey.M;
            case Keyboard.KEY_N:
                return ImGuiKey.N;
            case Keyboard.KEY_O:
                return ImGuiKey.O;
            case Keyboard.KEY_P:
                return ImGuiKey.P;
            case Keyboard.KEY_Q:
                return ImGuiKey.Q;
            case Keyboard.KEY_R:
                return ImGuiKey.R;
            case Keyboard.KEY_S:
                return ImGuiKey.S;
            case Keyboard.KEY_T:
                return ImGuiKey.T;
            case Keyboard.KEY_U:
                return ImGuiKey.U;
            case Keyboard.KEY_V:
                return ImGuiKey.V;
            case Keyboard.KEY_W:
                return ImGuiKey.W;
            case Keyboard.KEY_X:
                return ImGuiKey.X;
            case Keyboard.KEY_Y:
                return ImGuiKey.Y;
            case Keyboard.KEY_Z:
                return ImGuiKey.Z;
            case Keyboard.KEY_F1:
                return ImGuiKey.F1;
            case Keyboard.KEY_F2:
                return ImGuiKey.F2;
            case Keyboard.KEY_F3:
                return ImGuiKey.F3;
            case Keyboard.KEY_F4:
                return ImGuiKey.F4;
            case Keyboard.KEY_F5:
                return ImGuiKey.F5;
            case Keyboard.KEY_F6:
                return ImGuiKey.F6;
            case Keyboard.KEY_F7:
                return ImGuiKey.F7;
            case Keyboard.KEY_F8:
                return ImGuiKey.F8;
            case Keyboard.KEY_F9:
                return ImGuiKey.F9;
            case Keyboard.KEY_F10:
                return ImGuiKey.F10;
            case Keyboard.KEY_F11:
                return ImGuiKey.F11;
            case Keyboard.KEY_F12:
                return ImGuiKey.F12;
            case Keyboard.KEY_F13:
                return ImGuiKey.F13;
            case Keyboard.KEY_F14:
                return ImGuiKey.F14;
            case Keyboard.KEY_F15:
                return ImGuiKey.F15;
            case Keyboard.KEY_F16:
                return ImGuiKey.F16;
            case Keyboard.KEY_F17:
                return ImGuiKey.F17;
            case Keyboard.KEY_F18:
                return ImGuiKey.F18;
            case Keyboard.KEY_F19:
                return ImGuiKey.F19;
            case Keyboard.KEY_APOSTROPHE:
                return ImGuiKey.Apostrophe;
            case Keyboard.KEY_COMMA:
                return ImGuiKey.Comma;
            case Keyboard.KEY_MINUS:
                return ImGuiKey.Minus;
            case Keyboard.KEY_PERIOD:
                return ImGuiKey.Period;
            case Keyboard.KEY_SLASH:
                return ImGuiKey.Slash;
            case Keyboard.KEY_SEMICOLON:
                return ImGuiKey.Semicolon;
            case Keyboard.KEY_EQUALS:
                return ImGuiKey.Equal;
            case Keyboard.KEY_LBRACKET:
                return ImGuiKey.LeftBracket;
            case Keyboard.KEY_BACKSLASH:
                return ImGuiKey.Backslash;
            case Keyboard.KEY_RBRACKET:
                return ImGuiKey.RightBracket;
            case Keyboard.KEY_GRAVE:
                return ImGuiKey.GraveAccent;
            case Keyboard.KEY_CAPITAL:
                return ImGuiKey.CapsLock;
            case Keyboard.KEY_SCROLL:
                return ImGuiKey.ScrollLock;
            case Keyboard.KEY_NUMLOCK:
                return ImGuiKey.NumLock;
            case Keyboard.KEY_SYSRQ:
                return ImGuiKey.PrintScreen;
            case Keyboard.KEY_PAUSE:
                return ImGuiKey.Pause;
            case Keyboard.KEY_NUMPAD0:
                return ImGuiKey.Keypad0;
            case Keyboard.KEY_NUMPAD1:
                return ImGuiKey.Keypad1;
            case Keyboard.KEY_NUMPAD2:
                return ImGuiKey.Keypad2;
            case Keyboard.KEY_NUMPAD3:
                return ImGuiKey.Keypad3;
            case Keyboard.KEY_NUMPAD4:
                return ImGuiKey.Keypad4;
            case Keyboard.KEY_NUMPAD5:
                return ImGuiKey.Keypad5;
            case Keyboard.KEY_NUMPAD6:
                return ImGuiKey.Keypad6;
            case Keyboard.KEY_NUMPAD7:
                return ImGuiKey.Keypad7;
            case Keyboard.KEY_NUMPAD8:
                return ImGuiKey.Keypad8;
            case Keyboard.KEY_NUMPAD9:
                return ImGuiKey.Keypad9;
            case Keyboard.KEY_DECIMAL:
                return ImGuiKey.KeypadDecimal;
            case Keyboard.KEY_DIVIDE:
                return ImGuiKey.KeypadDivide;
            case Keyboard.KEY_MULTIPLY:
                return ImGuiKey.KeypadMultiply;
            case Keyboard.KEY_SUBTRACT:
                return ImGuiKey.KeypadSubtract;
            case Keyboard.KEY_ADD:
                return ImGuiKey.KeypadAdd;
            case Keyboard.KEY_NUMPADEQUALS:
                return ImGuiKey.KeypadEqual;
            case Keyboard.KEY_APPS:
                return ImGuiKey.Menu;
            default:
                return ImGuiKey.None;
        }
    }
    
    @Override
    public void accept(ImGuiIO imGuiIO) {
        ImGuiIO io = ImGui.getIO();

        // set display size
        float ww = (float) Display.getWidth();
        float wh = (float) Display.getHeight();
        io.setDisplaySize(ww, wh);
        io.setDisplayFramebufferScale(1, 1);

        // todo mc tickdelta
        io.setDeltaTime(1);

        // mouse input
        io.setMousePos((float) Mouse.getX(), wh - (float) Mouse.getY());
        for (int i = 0; i < mouseButtons.length; i++) {
            io.setMouseDown(i, mouseButtons[i] || Mouse.isButtonDown(i));
            mouseButtons[i] = false;
        }
        
        io.setMouseWheel(io.getMouseWheel() + (float) (Mouse.getEventDWheel() / 120));
        
        for (KeyInput i : inputKeys) {
            io.addKeyEvent(keyToImGuiKey(i.key), i.state);
            io.setKeyCtrl(i.key == Keyboard.KEY_LCONTROL && i.state);
            io.setKeyShift(i.key == Keyboard.KEY_LSHIFT && i.state);
            io.setKeyAlt(i.key == Keyboard.KEY_LMENU && i.state);
            io.setKeySuper(i.key == Keyboard.KEY_LMETA && i.state);
        }

        for (Character c : inputChars) {
            io.addInputCharacter(c);
        }
    }

    @Override
    public int inputPriority() {
        return InputListener.super.inputPriority();
    }

    @Override
    public boolean onMouseButton(int button, boolean state) {
        if (state && button > 0 && button < mouseButtons.length) {
            mouseButtons[button] = true;
        }
        return InputListener.super.onMouseButton(button, state);
    }

    @Override
    public boolean onMouseScroll(float scrollX, float scrollY) {
        mouseScrolls[0] = (float) (Mouse.getEventDWheel() / 120);
        return InputListener.super.onMouseScroll(scrollX, scrollY);
    }

    @Override
    public boolean onKey(int key, boolean state) {
        inputKeys.add(new KeyInput(key, state));
        return InputListener.super.onKey(key, state);
    }

    @Override
    public boolean onChar(char c) {
        inputChars.add(Keyboard.getEventCharacter());
        return InputListener.super.onChar(c);
    }
    
    public void tick() {
        inputChars.clear();
        inputKeys.clear();
        for (boolean button : mouseButtons) {
            button = false;
        }
    }
}
