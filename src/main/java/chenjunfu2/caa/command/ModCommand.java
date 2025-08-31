package chenjunfu2.caa.command;

import carpet.utils.CommandHelper;
import chenjunfu2.caa.CAA;
import chenjunfu2.caa.carpet.CarpetAbsAdditionSettings;
import chenjunfu2.caa.translations.ModTranslations;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public class ModCommand
{
	//注册所有的自定义命令
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment)
	{
		dispatcher.register(
			literal("test_bool")
			.requires(source -> CommandHelper.canUseCommand(source, CarpetAbsAdditionSettings.test_bool))
			.then(argument("int", IntegerArgumentType.integer())
			.executes(context ->
			{
				CAA.LOGGER.info("cmd test_bool");
				
				Integer arg = context.getArgument("int", Integer.class);
				context.getSource().sendFeedback(()-> Text.of(ModTranslations.format(CAA.MOD_ID, "command.test_bool.success", arg)), true);
				return 1;
			}))
		);
	}
}
