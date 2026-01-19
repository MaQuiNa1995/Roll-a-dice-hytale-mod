package maquina1995.github.maqui.roll.command;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import javax.annotation.Nonnull;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;

/**
 * Custom command of <code>/roll number<code>
 * 
 * this command print in the chat a simple message of a roll of a simple dice with custom max value <code>/roll 50</code>
 */
public class RollCommandWithArguments extends AbstractCommand {

	/**
	 * default value
	 */
	private static final int MAX_DEFAULT_VALUE = 100;

	/**
	 * java random object
	 */
	private final Random random = new Random();

	/**
	 * Required parameter
	 */
	private final RequiredArg<Integer> RequiredArg = this.withRequiredArg("max", "set max value of the dice",
			ArgTypes.INTEGER);
	/**
	 * max allowed value
	 */
	private static final Integer MAX_VALUE = 100000;

	public RollCommandWithArguments() {
		super("roll", "roll a dice with 1-100 or custom value", false);
		addUsageVariant(new DefaultRollCommand());
		setPermissionGroup(null);
	}

	@Override
	public CompletableFuture<Void> execute(@Nonnull CommandContext context) {
		Integer maxValue = this.getValue(context);
		int result = random.nextInt(maxValue) + 1;

		context.sendMessage(Message.raw(context.sender().getDisplayName() + " rolled a: " + result + " !"));
		return CompletableFuture.<Void>completedFuture(null);
	}

	protected int getValue(CommandContext context) {
		Integer maxValue = context.get(this.RequiredArg);

		try {
			// if it is greater than 100000
			if (maxValue > MAX_VALUE) {
				context.sendMessage(
						Message.raw("The number is too large! Maximum allowed is " + MAX_VALUE + " setting to 100000"));
				maxValue = 100000;
				// if it is lesser than 1
			} else if (maxValue < 1) {
				context.sendMessage(Message.raw("The number must be at least 1, setting to 100"));
				maxValue = MAX_DEFAULT_VALUE;
			}

			// If an error parsing argument
		} catch (Exception e) {
			context.sendMessage(Message.raw("The argument provided is not a valid number, setting to 100"));
			maxValue = MAX_DEFAULT_VALUE;
		}
		return maxValue;
	}

	@Override
	public boolean hasPermission(CommandSender sender) {
		return true;
	}

}
