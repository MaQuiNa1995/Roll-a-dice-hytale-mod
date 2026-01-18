package maquina1995.github.maqui.roll.command;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;

/**
 * Custom command of <code>/roll<code>
 * 
 * this command print in the chat a simple message of a roll of a simple dice of 100 of max value
 * 
 */
public class DefaultRollCommand extends AbstractCommand {
	
	private final Random random = new Random();

	public DefaultRollCommand() {
		super("roll a dice 1-100");
		setPermissionGroup(null);
	}
	
	@Override
	protected CompletableFuture<Void> execute(@Nonnull CommandContext context) {

		int result = this.random.nextInt(100) + 1;
		
		context.sendMessage(Message.raw(context.sender().getDisplayName() + " rolled a: " + result + " !"));
		return CompletableFuture.<Void>completedFuture(null);
	}

	@Override
	public boolean hasPermission(CommandSender sender) {
		return true;
	}

}
