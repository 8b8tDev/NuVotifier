package com.vexsoftware.votifier.forwarding;

import com.vexsoftware.votifier.support.forwarding.AbstractPluginMessagingForwardingSink;
import com.vexsoftware.votifier.support.forwarding.ForwardedVoteListener;
import org.apache.commons.lang3.Validate;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.logging.Level;

/**
 * Created by Joe Hirschfeld on 10/20/2015.
 */
public class BukkitPluginMessagingForwardingSink extends AbstractPluginMessagingForwardingSink {

    public BukkitPluginMessagingForwardingSink(Plugin p, String channel, ForwardedVoteListener listener) {
        super(listener);
        Validate.notNull(channel, "Channel cannot be null.");
        this.channel = channel;
        this.p = p;
        this.messageListener = (receivedChannel, player, bytes) -> {
            try {
                handlePluginMessage(bytes, listener);
            } catch (Exception e) {
                p.getLogger().log(Level.SEVERE, "There was an unknown error when processing a forwarded vote.", e);
            }
        };
        Bukkit.getMessenger().registerIncomingPluginChannel(p, channel, messageListener);
    }

    private final Plugin p;
    private final String channel;
    private final PluginMessageListener messageListener;

    @Override
    public void halt() {
        Bukkit.getMessenger().unregisterIncomingPluginChannel(p, channel, messageListener);
    }
}
