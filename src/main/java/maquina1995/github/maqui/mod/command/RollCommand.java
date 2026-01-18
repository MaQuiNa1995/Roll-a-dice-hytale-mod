package maquina1995.github.maqui.mod.command;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;

public class RollCommand extends AbstractCommand {

	private Random random = new Random();

	public RollCommand() {
		super("roll", "Tira un dado del 1-100", false);
		setPermissionGroup(null);
	}
	
	@Nullable
	@Override
	protected CompletableFuture<Void> execute(@Nonnull CommandContext context) {

		int result = this.random.nextInt(100) + 1;
		
		context.sendMessage(Message.raw(context.sender().getDisplayName() + " ha sacado un: " + result + " !"));
		return CompletableFuture.<Void>completedFuture(null);
	}

	@Override
	public boolean hasPermission(CommandSender sender) {
		return true;
	}
	
}
