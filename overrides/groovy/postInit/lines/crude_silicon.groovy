package postInit.lines

import classes.TJMaterials
import gregtech.api.recipes.RecipeMaps
import gregtech.api.unification.OreDictUnifier
import gregtech.api.unification.material.MarkerMaterials
import gregtech.api.unification.material.Materials
import gregtech.api.unification.ore.OrePrefix
import net.minecraft.item.ItemStack
import net.minecraftforge.event.ForgeEventFactory

// silicon crystal mixture
RecipeMaps.MIXER_RECIPES.recipeBuilder()
        .input(OrePrefix.dust, Materials.Silicon, 32)
        .input(OrePrefix.dustTiny, Materials.NetherQuartz)
        .output(OrePrefix.dust, TJMaterials.SiliconCrystalDust, 32)
        .EUt(17).duration(30)
        .buildAndRegister()
RecipeMaps.MIXER_RECIPES.recipeBuilder()
        .input(OrePrefix.dust, Materials.Silicon, 32)
        .input(OrePrefix.dustTiny, Materials.CertusQuartz)
        .output(OrePrefix.dust, TJMaterials.SiliconCrystalDust, 32)
        .EUt(17).duration(30)
        .buildAndRegister()
RecipeMaps.MIXER_RECIPES.recipeBuilder()
        .input(OrePrefix.dust, Materials.Silicon, 32)
        .input(OrePrefix.dustTiny, Materials.Quartzite)
        .output(OrePrefix.dust, TJMaterials.SiliconCrystalDust, 32)
        .EUt(17).duration(30)
        .buildAndRegister()

// crude silicon boule
for (String oreDict : new String[]{'coal', 'dustCoal', 'blockCoal', 'charcoal', 'dustCharcoal', 'blockCharcoal', 'fuelCoke', 'dustCoke', 'blockFuelCoke',
        'gemLignite', 'dustLignite', 'blockLignite'}) {
    ItemStack stack = OreDictUnifier.get(oreDict)
    int stackSize = 32000 / ForgeEventFactory.getItemBurnTime(stack) as int
    if (stack.isEmpty() || stackSize < 1) continue
    RecipeMaps.PRIMITIVE_BLAST_FURNACE_RECIPES.recipeBuilder()
            .input(OrePrefix.dust, TJMaterials.SiliconCrystalDust, 32)
            .input(oreDict, stackSize)
            .outputs(item('technological_journey:crude_boule'))
            .output(OrePrefix.dustTiny, Materials.DarkAsh, 8)
            .duration(4500)
            .buildAndRegister()
}
for (ItemStack fuelStack : new ItemStack[]{item('minecraft:coal'), item('minecraft:coal', 1)}) {
    fuelStack.setCount(20)
    RecipeMaps.PRIMITIVE_BLAST_FURNACE_RECIPES.recipeBuilder()
            .input(OrePrefix.dust, TJMaterials.SiliconCrystalDust, 32)
            .inputs(fuelStack)
            .outputs(item('technological_journey:crude_boule'))
            .output(OrePrefix.dustTiny, Materials.DarkAsh, 8)
            .duration(4500)
            .buildAndRegister()
}

// crude silicon wafer
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_boule'))
        .fluidInputs(Materials.Water.getFluid(5))
        .outputs(item('technological_journey:crude_wafer') * 8)
        .EUt(17).duration(400)
        .buildAndRegister()
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_boule'))
        .fluidInputs(Materials.DistilledWater.getFluid(3))
        .outputs(item('technological_journey:crude_wafer') * 8)
        .EUt(17).duration(200)
        .buildAndRegister()
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_boule'))
        .fluidInputs(Materials.Lubricant.getFluid(1))
        .outputs(item('technological_journey:crude_wafer') * 8)
        .EUt(17).duration(100)
        .buildAndRegister()

// crude silicon CPU
RecipeMaps.LASER_ENGRAVER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_wafer'))
        .input(OrePrefix.craftingLens, MarkerMaterials.Color.White)
        .outputs(item('technological_journey:crude_wafer_central_processing_unit') * 2)
        .EUt(8).duration(60)
        .buildAndRegister()

// crude silicon central processing unit
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_wafer_central_processing_unit'))
        .fluidInputs(Materials.Water.getFluid(5))
        .outputs(item('technological_journey:crude_plate_central_processing_unit') * 6)
        .EUt(17).duration(400)
        .buildAndRegister()
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_wafer_central_processing_unit'))
        .fluidInputs(Materials.DistilledWater.getFluid(3))
        .outputs(item('technological_journey:crude_plate_central_processing_unit') * 6)
        .EUt(17).duration(200)
        .buildAndRegister()
RecipeMaps.CUTTER_RECIPES.recipeBuilder()
        .inputs(item('technological_journey:crude_wafer_central_processing_unit'))
        .fluidInputs(Materials.Lubricant.getFluid(1))
        .outputs(item('technological_journey:crude_plate_central_processing_unit') * 6)
        .EUt(17).duration(100)
        .buildAndRegister()