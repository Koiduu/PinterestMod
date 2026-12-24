package net.koiduu.pinspo.mixin;

import net.minecraft.client.Camera;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Camera.class)
public interface CameraAccessor {

    @Invoker("setPosition")
    void pinspo$setPosition(Vec3 position);

    @Invoker("setRotation")
    void pinspo$setRotation(float yRot, float xRot);

    @Accessor("detached")
    boolean pinspo$detached();

    @Accessor("detached")
    void pinspo$setDetached(boolean detached);

    @Accessor("fov")
    float pinspo$fov();

    @Accessor("fov")
    void pinspo$setFov(float fov);

    @Accessor("depthFar")
    float pinspo$depthFar();

    @Invoker("setupPerspective")
    void pinspo$setupPerspective(float near, float far, float fov, float width, float height);

    @Invoker("prepareCullFrustum")
    void pinspo$prepareCullFrustum();

    @Invoker("calculateFogType")
    FogType pinspo$calculateFogType();

    @Accessor("fogType")
    void pinspo$setFogType(FogType fogType);
}
