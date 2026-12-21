package cn.mmf.tls.combo;

import cn.mmf.tls.TheLastSmith;
import cn.mmf.tls.slasharts.SakuraBlisteringSwords;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.ability.StunManager;
import mods.flammpfeil.slashblade.init.DefaultResources;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.registry.combo.motion.RootMotionSettings;
import mods.flammpfeil.slashblade.util.AttackManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ComboStateRegistry {
    public static final DeferredRegister<ComboState> COMBO_STATE = DeferredRegister.create(ComboState.REGISTRY_KEY,
            TheLastSmith.MODID);
    // 2026-12-21:15-12 Use SlashBlade's player motion VMD as the horizontal root motion source for every TLS combo, matching the registered VMD clips.
    // 2026-12-21:15-12 使用拔刀剑的玩家动作 VMD 作为全部 TLS 连招的水平根运动源，与已注册的 VMD 片段一致。
    // 2026-12-21:15-12 Horizontal-only avoids applying the posture offsets on the body bone's Y axis; edge backup stays enabled by default.
    // 2026-12-21:15-12 仅水平方向可避免应用 body 骨骼 Y 轴的姿态偏移；边缘退避保持默认开启。
    private static final ResourceLocation TLS_PLAYER_MOTION = SlashBlade.prefix("model/pa/player_motion.vmd");
    private static final RootMotionSettings TLS_ROOT_MOTION =
            RootMotionSettings.horizontal().motionLoc(TLS_PLAYER_MOTION).build();
    // 2026-12-21:15-10 Enable the 2.2.3 native left-click combo channel on every TLS ComboState (covers air, block and charging clicks).
    // 2026-12-21:15-10 为全部 TLS 自定义连招状态启用 2.2.3 原生左键连招通道（覆盖挥空、对准方块与蓄力期间左键）。
    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A1 = COMBO_STATE.register("odachi_combo_a1",
            ComboState.Builder.newInstance().startAndEnd(400, 459).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(ComboState.TimeoutNext.buildFromFrame(17, entity -> TheLastSmith.prefix("odachi_combo_a2")))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("odachi_combo_a1_end"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(3, (entityIn) ->
                                    AttackManager.doSlash(entityIn, -30, Vec3.ZERO, false, AttackManager.isPowered(entityIn),
                                            AttackManager.isPowered(entityIn) ? 1.5F : 1.1F)
                            )
                            .build())
                    .addHitEffect(StunManager::setStun)
                    ::build);

    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A1_END = COMBO_STATE.register("odachi_combo_a1_end",
            ComboState.Builder.newInstance().startAndEnd(459, 488).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);

    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A2 = COMBO_STATE.register("odachi_combo_a2",
            ComboState.Builder.newInstance().startAndEnd(814, 839).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(ComboState.TimeoutNext.buildFromFrame(8, entity -> TheLastSmith.prefix("odachi_combo_a3")))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("odachi_combo_a2_end"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, (entityIn) ->
                                    AttackManager.doSlash(entityIn, 180 + 75, Vec3.ZERO, false, AttackManager.isPowered(entityIn),
                                            AttackManager.isPowered(entityIn) ? 1.5F : 1.1F)
                            ).build())
                    .addHitEffect(StunManager::setStun)::build);
    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A2_END = COMBO_STATE.register("odachi_combo_a2_end",
            ComboState.Builder.newInstance().startAndEnd(839, 877).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("odachi_combo_a2_end2"))::build);
    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A2_END2 = COMBO_STATE.register("odachi_combo_a2_end2",
            ComboState.Builder.newInstance().startAndEnd(877, 894).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);

    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A3 = COMBO_STATE.register("odachi_combo_a3",
            ComboState.Builder.newInstance().startAndEnd(900, 1013).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(ComboState.TimeoutNext.buildFromFrame(33, entity -> SlashBlade.prefix("none")))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("odachi_combo_a3_end"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(15, (entityIn) ->
                                    AttackManager.doSlash(entityIn, 35, Vec3.ZERO, false, true,
                                            AttackManager.isPowered(entityIn) ? 1.6F : 1.1F))
                            .put(17, (entityIn) -> AttackManager.doSlash(entityIn, 40, true, true))
                            .put(19, (entityIn) -> AttackManager.doSlash(entityIn, 30, true, true))
                            .build())
                    // 2026-12-21:15-05 Restored the 1.20.1 360-degree spin with 2.2.3 rotation keyframes (72 degrees per tick on ticks 13-17, reset at 18).
                    // 2026-12-21:15-05 使用 2.2.3 旋转关键帧恢复 1.20.1 的 360 度旋转（第 13-17 tick 每 tick 72 度，第 18 tick 归零）。
                    .rotationKeyframe(13, 72)
                    .rotationKeyframe(14, 144)
                    .rotationKeyframe(15, 216)
                    .rotationKeyframe(16, 288)
                    .rotationKeyframe(17, 360)
                    .rotationKeyframe(18, 0)
                    // 2026-12-21:15-05 Removed the old extra Judgement Cut finisher; 2.2.3 releases it through the blade's judgement_cut SA state.
                    // 2026-12-21:15-05 移除旧的额外次元斩收招；2.2.3 通过刀的 judgement_cut 斩击技状态正常释放。
                    .addHitEffect(StunManager::setStun)::build);
    public static final DeferredHolder<ComboState, ComboState> ODACHI_COMBO_A3_END = COMBO_STATE.register("odachi_combo_a3_end",
            ComboState.Builder.newInstance().startAndEnd(1013, 1061).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);

    public static final DeferredHolder<ComboState, ComboState> FUSHIGIRI_LEFT = COMBO_STATE.register("fushigiri_left",
            ComboState.Builder.newInstance().startAndEnd(400, 415).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .next((entity) -> TheLastSmith.prefix("fushigiri_left"))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("fushigiri_right"))
                    .clickAction((entityIn) -> AttackManager.doSlash(entityIn, -30F, Vec3.ZERO, false, true, 1.5F))
                    // 2026-12-21:15-05 No rotation keyframes are needed here: 2.2.3 reads rotation per ComboState (default 0), matching the old resetRot.
                    // 2026-12-21:15-05 此处无需旋转关键帧：2.2.3 按 ComboState 独立读取旋转（默认 0），与旧的 resetRot 等价。
                    .addHitEffect(StunManager::setStun)::build);

    public static final DeferredHolder<ComboState, ComboState> FUSHIGIRI_RIGHT = COMBO_STATE.register("fushigiri_right",
            ComboState.Builder.newInstance().startAndEnd(1816, 1859).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .next((entity) -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("fushigiri_finish"))
                    .clickAction((entityIn) -> AttackManager.doSlash(entityIn, 30F, Vec3.ZERO, false, true, 1.5F))
                    .addHitEffect(StunManager::setStun)::build);

    public static final DeferredHolder<ComboState, ComboState> FUSHIGIRI_FINISH = COMBO_STATE.register("fushigiri_finish",
            ComboState.Builder.newInstance().startAndEnd(1859, 1886).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);

    // 2026-12-21:15-05 Restored the 1.20.1 Ashina Cross state id, next=none, ticks 0/6 and non-critical slash calls; 2.2.3 processes tick 0 on a fresh state.
    // 2026-12-21:15-05 恢复 1.20.1 苇名十字斩的状态 ID、next=none、tick 0/6 与非暴击斩击；2.2.3 对新状态会处理 tick 0。
    public static final DeferredHolder<ComboState, ComboState> IAI_CROSS = COMBO_STATE.register("iai_cross_slash",
            ComboState.Builder.newInstance().startAndEnd(200, 218)
                    .priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .next(ComboState.TimeoutNext.buildFromFrame(9,
                            entity -> SlashBlade.prefix("none")))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("iai_cross_end"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, (entityIn) -> AttackManager.doSlash(entityIn, -22.5F, false, false, 0.75f))
                            .put(6, (entityIn) -> AttackManager.doSlash(entityIn, 180 - 82.5F, false, false, 0.75f))
                            .build())
                    .addHitEffect(StunManager::setStun)::build);

    public static final DeferredHolder<ComboState, ComboState> IAI_CROSS_END = COMBO_STATE.register("iai_cross_end",
            ComboState.Builder.newInstance().startAndEnd(218, 281).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("iai_cross_end2"))::build);

    public static final DeferredHolder<ComboState, ComboState> IAI_CROSS_END2 = COMBO_STATE.register("iai_cross_end2",
            ComboState.Builder.newInstance().startAndEnd(281, 306).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);

    public static final DeferredHolder<ComboState, ComboState> SAKURA_BLISTERING_SWORDS = COMBO_STATE.register(
            "sakura_blistering_swords",
            ComboState.Builder.newInstance().startAndEnd(400, 459).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation)
                    .next(ComboState.TimeoutNext.buildFromFrame(15, entity -> SlashBlade.prefix("none")))
                    .nextOfTimeout(entity -> TheLastSmith.prefix("sakura_blistering_swords_end"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(2, (entityIn) -> AttackManager.doSlash(entityIn, -30F, Vec3.ZERO, false, false, 0.1F))
                            .put(3, (entityIn) -> SakuraBlisteringSwords.summonSwords(entityIn, false, 4)).build())
                    .addHitEffect(StunManager::setStun)::build);

    public static final DeferredHolder<ComboState, ComboState> SAKURA_BLISTERING_SWORDS_END = COMBO_STATE.register(
            "sakura_blistering_swords_end",
            ComboState.Builder.newInstance().startAndEnd(459, 488).priority(50).enableLeftClickCombo().rootMotion(TLS_ROOT_MOTION)
                    .motionLoc(DefaultResources.ExMotionLocation).next(entity -> SlashBlade.prefix("none"))
                    .nextOfTimeout(entity -> SlashBlade.prefix("none"))
                    .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                            .put(0, AttackManager::playQuickSheathSoundAction).build())
                    .releaseAction(ComboState::releaseActionQuickCharge)::build);
}
