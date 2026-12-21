package cn.mmf.tls.compat.playanim;

import cn.mmf.tls.combo.ComboStateRegistry;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.compat.playerAnim.VmdAnimation;
import mods.flammpfeil.slashblade.event.client.PlayerAnimationInitEvent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = cn.mmf.tls.TheLastSmith.MODID, value = Dist.CLIENT)
public class PlayerAnimationRegisterEvent {
    private static final ResourceLocation MotionLocation = ResourceLocation.fromNamespaceAndPath(SlashBlade.MODID,
            "model/pa/player_motion.vmd");

    // 2026-12-21:14-25 Migrated to SlashBlade's PlayerAnimationInitEvent and Supplier factories, required since PlayerAnimationOverrider stores Supplier<IAnimation> values.
    // 2026-12-21:14-25 迁移到拔刀剑的 PlayerAnimationInitEvent 与 Supplier 工厂，自 PlayerAnimationOverrider 改为存储 Supplier<IAnimation> 后必需。
    @SubscribeEvent
    public static void onRegisterPlayerAnim(PlayerAnimationInitEvent event) {
        if (ModList.get().isLoaded("playeranimator")) {
            event.register(ComboStateRegistry.SAKURA_BLISTERING_SWORDS.getId(),
                    () -> new VmdAnimation(MotionLocation, 400, 488, false));
            event.register(ComboStateRegistry.ODACHI_COMBO_A1.getId(),
                    () -> new VmdAnimation(MotionLocation, 400, 488, false));
            event.register(ComboStateRegistry.ODACHI_COMBO_A2.getId(),
                    () -> new VmdAnimation(MotionLocation, 814, 894, false));
            event.register(ComboStateRegistry.ODACHI_COMBO_A3.getId(),
                    () -> new VmdAnimation(MotionLocation, 900, 1061, false));
            event.register(ComboStateRegistry.FUSHIGIRI_LEFT.getId(),
                    () -> new VmdAnimation(MotionLocation, 400, 415, false));
            event.register(ComboStateRegistry.FUSHIGIRI_RIGHT.getId(),
                    () -> new VmdAnimation(MotionLocation, 1816, 1886, false));
            event.register(ComboStateRegistry.IAI_CROSS.getId(),
                    () -> new VmdAnimation(MotionLocation, 200, 306, false));
        }
    }
}
