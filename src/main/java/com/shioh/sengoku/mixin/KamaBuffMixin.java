package com.shioh.sengoku.mixin;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class KamaBuffMixin {

    @Inject(
        method = "getDefaultAttributeModifiers",
        at = @At("RETURN"),
        cancellable = true
    )
    private void buffHoeDamage(CallbackInfoReturnable<Multimap<Attribute, AttributeModifier>> cir) {
        Item self = (Item) (Object) this;

        if (!(self instanceof HoeItem)) return;

        Multimap<Attribute, AttributeModifier> original = cir.getReturnValue();
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.putAll(original);

        // Only add attack damage for main hand
        builder.put(
            Attributes.ATTACK_DAMAGE.value(),
            new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath("sengoku", "hoe_damage_buff"),
                5.0,
                AttributeModifier.Operation.ADD_VALUE
            )
        );

        cir.setReturnValue(builder.build());
    }
}
