package net.koiduu.pinspo;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;

/**
 * An image registered as a texture, together with its pixels. The texture manager only borrows textures it
 * did not load itself: releasing the id does not free them, so whoever creates one of these must close it.
 */
public final class PinTexture implements AutoCloseable {

    private final Identifier id;
    private final NativeImage pixels;
    private final TextureResources resources;

    /** Uploads the image under the id and takes ownership of it. */
    public PinTexture(Identifier id, String label, NativeImage image) {
        this.id = id;
        this.pixels = image;
        this.resources = TextureResources.from2dImage(() -> label, image);
        Minecraft.getInstance().getTextureManager().registerProvider(id, new ExternalTextureProvider(resources));
    }

    public NativeImage getPixels() {
        return pixels;
    }

    @Override
    public void close() {
        Minecraft.getInstance().getTextureManager().release(id);
        resources.close();
        pixels.close();
    }
}
