package dev.geco.gsit.mcv.v26_2.model;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

/** 发包用玩家外观；不注册到世界，不加载真人统计、进度或网络连接。 */
public final class PoseAvatar extends Player {
    public PoseAvatar(ServerLevel level, GameProfile profile) {
        super(level, profile);
    }

    @Override
    public GameType gameMode() {
        return GameType.SURVIVAL;
    }
}
