package net.flugi.perpetuality;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.flugi.perpetuality.attachment.Focus;
import net.flugi.perpetuality.attachment.ModDataAttachments;
import net.flugi.perpetuality.block.ModBlocks;
import net.flugi.perpetuality.block.entity.ModBlockEntities;
import net.flugi.perpetuality.effect.ModEffects;
import net.flugi.perpetuality.item.ModFoodComponents;
import net.flugi.perpetuality.item.ModItems;
import net.flugi.perpetuality.recipe.ModRecipes;
import net.flugi.perpetuality.sounds.ModSounds;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;
import java.util.function.Supplier;

public class Perpetuality implements ModInitializer {
	public static final String MOD_ID = "perpetuality";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	public static Supplier<Player> interiority = () -> {
		throw new NotImplementedException("attempted external self reference");
	};

	public static Player self() {
		return interiority.get();
	}

	public static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> payloadId(String identififer) {
		return new CustomPacketPayload.Type<>(id(identififer));
	}


	public static final SimpleParticleType BOIL_PARTICLE = FabricParticleTypes.simple();


	@Override
	public void onInitialize() {

		PerpetualityConfig.load();


		if (PerpetualityConfig.INSTANCE.vanilla_stew_rebalance) {
			opStewRebalance(Items.MUSHROOM_STEW, 16, ModFoodComponents.MUSHROOM_STEW);
			opStewRebalance(Items.RABBIT_STEW, 16, Foods.RABBIT_STEW);
			opStewRebalance(Items.BEETROOT_SOUP, 16, ModFoodComponents.BEETROOT_SOUP);
		}


		ModItems.initialize();
		ModBlocks.initialize();
		ModRecipes.initialize();
		ModBlockEntities.initialize();
		ModSounds.init();
		ModDataAttachments.init();
		ModEffects.init();


		Registry.register(BuiltInRegistries.PARTICLE_TYPE, Perpetuality.id("boil_particle"), BOIL_PARTICLE);


		ServerPlayerEvents.JOIN.register((player) -> {

			Random r = new Random();

			Focus.get(player).setMaxFocus((60*20+ player.getAttachedOrCreate(ModDataAttachments.FUN,() -> r.nextInt(100))));
			Perpetuality.LOGGER.info("Fun: "+ String.valueOf(player.getAttached(ModDataAttachments.FUN)));
			Perpetuality.LOGGER.info("Focus: "+ String.valueOf(Focus.get(player).getCurrentFocus()));
			Perpetuality.LOGGER.info("MAX Focus: "+ String.valueOf(Focus.get(player).getMaxFocus()));
		});



		LOGGER.info("evil soup evil soup evil soup evil soup evil soup evil soup");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static void opStewRebalance(Item item, int count, FoodProperties foodComponent) {
		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(item, builder -> {
				int maxCount = item.getDefaultMaxStackSize();
				builder.set(DataComponents.MAX_STACK_SIZE, Math.max(maxCount, count))
						.set(DataComponents.FOOD, foodComponent);
			});
		});
	}

}

