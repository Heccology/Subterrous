package net.hecco.subterrous.registry.content;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.worldgen.biome.RedstoneCavesBiome;
import net.hecco.subterrous.definition.worldgen.biome.RootwoodThicketBiome;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

public class STBiomes {
    public static final ResourceKey<Biome> REDSTONE_CAVES = ResourceKey.create(Registries.BIOME, Subterrous.id("redstone_caves"));
    public static final ResourceKey<Biome> ROOTWOOD_THICKET = ResourceKey.create(Registries.BIOME, Subterrous.id("rootwood_thicket"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(REDSTONE_CAVES, RedstoneCavesBiome.create(ctx));
        ctx.register(ROOTWOOD_THICKET, RootwoodThicketBiome.create(ctx));
    }

    public static void registerBiomePlacement() {
//        if (!NLServices.PLATFORM.isModLoaded("lithostitched")) {
//        if (Services.CONFIG.getBoolConfigValue("redstoneCavesCanGenerate")) {
            BiomePlacement.addOverworld(REDSTONE_CAVES, new Climate.ParameterPoint(
                    Climate.Parameter.span(-1.0F, 0.0F),        // temperature
                    Climate.Parameter.span(-1.0F, -0.3F),        // humidity
                    Climate.Parameter.span(-0.3F, 0.8F),        // continentalness
                    Climate.Parameter.span(-0.3F, 0.4F),        // erosion
                    Climate.Parameter.span(0.8F, 2.2f),         // depth <!>
                    Climate.Parameter.span(-0.6F, 0.0f),     // weirdness
                    0 //offset(?)
            ));
//        }
//        if (Services.CONFIG.getBoolConfigValue("rootwoodThicketCanGenerate")) {
            BiomePlacement.addOverworld(ROOTWOOD_THICKET, new Climate.ParameterPoint(
                    Climate.Parameter.span(0.0F, 1.0F),            // temperature
                    Climate.Parameter.span(-0.1F, 0.8F),            // humidity
                    Climate.Parameter.span(-1.0F, 0.2F),            // continentalness
                    Climate.Parameter.span(0.8F, 1.0F),             // erosion
                    Climate.Parameter.span(0.3F, 0.8f),             // depth <!>
                    Climate.Parameter.point(0.2F),     // weirdness
                    0 //offset(?)
            ));
//        }
//        }
    }
}
