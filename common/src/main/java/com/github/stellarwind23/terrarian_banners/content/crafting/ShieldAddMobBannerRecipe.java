package com.github.stellarwind23.terrarian_banners.content.crafting;

import com.github.stellarwind22.shieldlib.init.ShieldLib;
import com.github.stellarwind22.shieldlib.lib.object.ShieldLibUtils;
import com.github.stellarwind23.terrarian_banners.content.component.TBComponentTypes;
import com.github.stellarwind23.terrarian_banners.content.item.TBItems;
import com.github.stellarwind23.terrarian_banners.content.component.ShieldMobBanner;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class ShieldAddMobBannerRecipe extends CustomRecipe {

    public ShieldAddMobBannerRecipe(CraftingBookCategory category) { super(category); }

    @Override
    public boolean matches(@NonNull CraftingInput input, Level level) { return !assemble(input, level.registryAccess()).isEmpty(); }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.@NonNull Provider provider) {
        ItemStack shield = ItemStack.EMPTY, banner = ItemStack.EMPTY;
        for (int i = 0; i < input.size(); i++) {
            ItemStack s = input.getItem(i);
            if (s.isEmpty()) continue;
            if (s.is(TBItems.MOB_BANNER.get()) && banner.isEmpty()) banner = s;
            else if (ShieldLibUtils.isShieldItem(s) && shield.isEmpty()) shield = s;
            else return ItemStack.EMPTY;
        }
        Identifier mob = banner.isEmpty() ? null : banner.get(TBComponentTypes.MOB_BANNER.get());
        if (shield.isEmpty() || mob == null) return ItemStack.EMPTY;
        if (shield.has(TBComponentTypes.SHIELD_MOB_BANNER.get())
                || shield.has(DataComponents.BANNER_PATTERNS) || shield.has(DataComponents.BASE_COLOR)) {
            return ItemStack.EMPTY;
        }

        ItemStack out = shield.copyWithCount(1);
        out.set(TBComponentTypes.SHIELD_MOB_BANNER.get(), new ShieldMobBanner(mob, shield.));
        return out;
    }

    @Override
    public @NonNull RecipeSerializer<? extends CustomRecipe> getSerializer() { return TBRecipes.ADD_MOB_BANNER.get(); }
}