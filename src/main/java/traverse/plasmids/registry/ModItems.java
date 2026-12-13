package traverse.plasmids.registry;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import traverse.plasmids.Globals;
import traverse.plasmids.items.*;
import traverse.plasmids.plasmids.*;

public class ModItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Globals.MODID);

	//Items
	public static final DeferredItem<Item> SYRINGE = ITEMS.registerSimpleItem("syringe", p -> p.stacksTo(16));
	public static final DeferredItem<Item> WRENCH = ITEMS.registerSimpleItem("wrench", p -> p.sword(ToolMaterial.IRON, 3.0F, -2.4F).durability(1000));
	public static final DeferredItem<CreativeItemEve> CREATIVE_EVE_HYPO = ITEMS.registerItem("creative_eve_hypo", CreativeItemEve::new, p -> p.stacksTo(1));
	public static final DeferredItem<ItemEveReader> EVE_READER = ITEMS.registerItem("eve_reader", ItemEveReader::new, p -> p.stacksTo(1));
	public static final DeferredItem<Item> EVE_SHARD = ITEMS.registerSimpleItem("eve_shard");
	public static final DeferredItem<ItemEveTrashCan> EVE_TRASH_CAN = ITEMS.registerItem("eve_trash_can", ItemEveTrashCan::new);
	public static final DeferredItem<ItemPlasmidCore> PLASMID_CORE = ITEMS.registerItem("plasmid_core", ItemPlasmidCore::new, p -> p.stacksTo(1));
	public static final DeferredItem<ItemEveSolution> EVE_SOLUTION = ITEMS.registerItem("eve_solution", ItemEveSolution::new);
	public static final DeferredItem<ItemEveLighter> EVE_LIGHTER = ITEMS.registerItem("eve_lighter", ItemEveLighter::new, p -> p.durability(64).setNoCombineRepair());

	//Plasmids
	public static final DeferredItem<PlasmidIncinerate> PLASMID_INCINERATE = ITEMS.registerItem("plasmid_incinerate", PlasmidIncinerate::new, p -> p.stacksTo(1));
	public static final DeferredItem<PlasmidSonicBoom> PLASMID_SONIC_BOOM = ITEMS.registerItem("plasmid_sonic_boom", PlasmidSonicBoom::new, p -> p.stacksTo(1));
	public static final DeferredItem<PlasmidCycloneTrap> PLASMID_CYCLONE_TRAP = ITEMS.registerItem("plasmid_cyclone_trap", PlasmidCycloneTrap::new, p -> p.stacksTo(1));
	public static final DeferredItem<PlasmidOrionSun> PLASMID_ORION_SUN = ITEMS.registerItem("plasmid_orion_sun", PlasmidOrionSun::new, p -> p.stacksTo(1));
	public static final DeferredItem<PlasmidFreeze> PLASMID_FREEZE = ITEMS.registerItem("plasmid_freeze", PlasmidFreeze::new, p -> p.stacksTo(1));

	//Consumables
	public static final DeferredItem<FoodPepBar> PEP_BAR = ITEMS.registerItem("pep_bar", FoodPepBar::new,
			p -> p.food(new FoodProperties.Builder().nutrition(1).saturationModifier(1.0F).alwaysEdible().build()));
	public static final DeferredItem<ItemEveHypo> EVE_HYPO = ITEMS.registerItem("eve_hypo", ItemEveHypo::new, p -> p.stacksTo(16));
	public static final DeferredItem<ItemMedKit> MED_KIT = ITEMS.registerItem("med_kit", ItemMedKit::new, p -> p.durability(10).setNoCombineRepair());
	public static final DeferredItem<ItemBeer> BEER = ITEMS.registerItem("beer", ItemBeer::new);
	public static final DeferredItem<ItemCoffee> ITEM_COFFEE = ITEMS.registerItem("item_coffee", ItemCoffee::new);
	public static final DeferredItem<ItemCigarette> ITEM_CIGARETTE = ITEMS.registerItem("item_cigarette", ItemCigarette::new, p -> p.durability(3));
	public static final DeferredItem<ItemFoodVial> FOOD_VIAL = ITEMS.registerItem("food_vial", ItemFoodVial::new, p -> p.stacksTo(16));
	public static final DeferredItem<ItemTestNeedle> TEST_NEEDLE = ITEMS.registerItem("test_needle", ItemTestNeedle::new);
	public static final DeferredItem<Item> BURNT_FOOD = ITEMS.registerSimpleItem("burnt_food", p -> p
			.food(new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).build(),
					Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.8F)).build())
			.cookingFuel(ContextIntProviders.COOKING_TIME_COAL));
}
