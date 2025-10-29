package com.emdya.glowcharm;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class GlowCharmItem extends Item {
    public GlowCharmItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient()) { //  Call the method, not the field
            // 200 ticks = 10 seconds
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 200, 0));
            user.sendMessage(net.minecraft.text.Text.literal("✨ You feel the glow!"), true);
        }
        return ActionResult.SUCCESS;
    }
}
