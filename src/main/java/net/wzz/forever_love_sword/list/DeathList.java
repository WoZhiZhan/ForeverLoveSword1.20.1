package net.wzz.forever_love_sword.list;

import net.minecraft.world.entity.Entity;

import java.util.HashSet;
import java.util.Set;

public class DeathList {
    private static final Set<String> name = new HashSet<>();
    private static final Set<String> players = new HashSet<>();
    public static boolean isDeath(Entity entity) {
        if (entity == null)
            return false;
        return name.contains(entity.getClass().getName());
    }
    public static void addDeath(Entity entity) {
        if (entity == null)
            return;
        name.add(entity.getClass().getName());
    }
    public static boolean isPlayer(Entity entity) {
        if (entity == null)
            return false;
        return players.contains(entity.getStringUUID());
    }
    public static void addPlayer(Entity entity) {
        if (entity == null)
            return;
        players.add(entity.getStringUUID());
    }
}
