package net.untitledduckmod.mixin.neoforge.compat.incubation;

//? if neoforge && < 1.21.11 {

/*import com.teamabnormals.blueprint.core.api.EggLayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.untitledduckmod.common.entity.WaterfowlEntity;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(WaterfowlEntity.class)
@Implements(@Interface(iface = EggLayer.class, prefix = "egg$"))
public abstract class WaterfowlEggLayerMixin {

    @Shadow(remap = false)
    protected int eggLayTime;

    @Shadow(remap = false)
    protected abstract SoundEvent getLayEggSound();

    public Item egg$getEggItem() {
        return ((WaterfowlEntity) (Object) this).getEggItem();
    }

    @Unique
    private boolean blueprint$birdJockey;

    public boolean egg$isBirdJockey() {
        return this.blueprint$birdJockey;
    }

    public void egg$setBirdJockey(boolean jockey) {
        this.blueprint$birdJockey = jockey;
    }

    public int egg$getEggTimer() {
        return this.eggLayTime;
    }

    public void egg$setEggTimer(int timer) {
        this.eggLayTime = timer;
    }

    public SoundEvent egg$getEggLayingSound() {
        return this.getLayEggSound();
    }

    public int egg$getNextEggTime(RandomSource random) {
        return ((WaterfowlEntity) (Object) this).getRandomLayTime();
    }
}
*///?}
