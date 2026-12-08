package com.ryumc.bentarm;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(BentArmMod.MOD_ID)
public class BentArmMod {
    public static final String MOD_ID = "bentarm";

    public BentArmMod() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            MinecraftForge.EVENT_BUS.register(this);
        }
    }

    @SubscribeEvent
    public void onRenderHand(RenderHandEvent event) {
        // Chỉ áp dụng khi tay trống ở góc nhìn thứ nhất (giống tính năng Angled/Lowered Arm của Quark)
        if (!event.getItemStack().isEmpty()) {
            return;
        }

        PoseStack poseStack = event.getPoseStack();
        boolean isMainHand = event.getHand() == InteractionHand.MAIN_HAND;
        int side = isMainHand ? 1 : -1;

        applyQuarkStyleArmPose(poseStack, side);
    }

    private void applyQuarkStyleArmPose(PoseStack poseStack, int side) {
        // Hạ nhẹ cánh tay xuống và đưa vào gần tâm màn hình một chút
        poseStack.translate(-0.07 * side, -0.08, -0.03);

        // Bẻ góc cánh tay chúc xuống phía trước giống Quark 1.12.2
        poseStack.mulPose(Axis.XP.rotationDegrees(32.0f));
        poseStack.mulPose(Axis.YP.rotationDegrees(-12.0f * side));
        poseStack.mulPose(Axis.ZP.rotationDegrees(6.0f * side));
    }
}
