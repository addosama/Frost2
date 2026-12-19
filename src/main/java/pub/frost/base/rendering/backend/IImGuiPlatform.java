package pub.frost.base.rendering.backend;

public interface IImGuiPlatform {
    boolean init(Object userdata);
    void newFrame();
}
