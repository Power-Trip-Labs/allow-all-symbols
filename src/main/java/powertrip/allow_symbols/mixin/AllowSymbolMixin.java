package powertrip.allow_symbols.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import net.minecraft.util.StringUtil;

@Mixin(StringUtil.class)

public class AllowSymbolMixin {
	@Overwrite
	public static boolean isAllowedChatCharacter(int i) {
		return true;
	}
}