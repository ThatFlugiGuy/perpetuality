package net.flugi.perpetuality.item;


import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.TeleportRandomlyConsumeEffect;

public class ModFoodComponents {

    public static final FoodProperties BEETROOT_SOUP = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.4F).build();
    public static final FoodProperties MUSHROOM_STEW = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.4F).build();

    public static final FoodProperties PERPETUAL_STEW = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.4F).build();
    public static final FoodProperties MEAT_STEW = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.7F).build();
    public static final FoodProperties VEGETABLE_STEW = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.4F).build();
    public static final FoodProperties KELP_STEW = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.6F).build();
    public static final FoodProperties DIRT_STEW = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.1F).build();
    public static final FoodProperties BORSCHT = new FoodProperties.Builder()
            .nutrition(10).saturationModifier(0.7F).build();
    public static final FoodProperties PORRIDGE = new FoodProperties.Builder()
            .nutrition(7).saturationModifier(0.2F).build();
    public static final FoodProperties FRUIT_PORRIDGE = new FoodProperties.Builder()
            .nutrition(7).saturationModifier(0.6F).build();
    public static final FoodProperties MASHED_POTATOES = new FoodProperties.Builder()
            .nutrition(7).saturationModifier(0.4F).build();
    public static final FoodProperties COCOA_CEREAL = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.4F).build();
    public static final FoodProperties BREAD_SOUP = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.5F).build();
    public static final FoodProperties APPLE_COMPOTE = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.5F).build();
    public static final FoodProperties CHORUS_COMPOTE = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.5F).build();
    public static final FoodProperties GLOW_BERRY_COMPOTE = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.5F).build();
    public static final FoodProperties SWEET_BERRY_COMPOTE = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.5F).build();
    public static final FoodProperties FRUIT_COMPOTE = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.5F).build();


    public static final Consumable FOOD = food().build();
    public static final Consumable DRINK = drink().build();

    public static final Consumable COCOA = food().onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE).build();
    public static final Consumable SPEED = drink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 100, 0), 1F))
            .build();
    public static final Consumable REGEN = drink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 0), 1F))
            .build();
    public static final Consumable GLOW = drink()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), 1F))
            .build();

    public static final Consumable CHORUS = drink().onConsume(new TeleportRandomlyConsumeEffect()).build();
    public static final Consumable GIVES_HUNGER = food()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 100, 1), 1F))
            .build();

    public static Consumable.Builder food() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.EAT).sound(SoundEvents.GENERIC_EAT).hasConsumeParticles(true);
    }

    public static Consumable.Builder drink() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).sound(SoundEvents.GENERIC_DRINK).hasConsumeParticles(false);
    }

}
