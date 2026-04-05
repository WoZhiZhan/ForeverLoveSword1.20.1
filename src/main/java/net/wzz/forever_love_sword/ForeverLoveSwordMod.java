/*
 *    MCreator note:
 *
 *    If you lock base mod element files, you can edit this file and it won't get overwritten.
 *    If you change your modid or package, you need to apply these changes to this file MANUALLY.
 *
 *    Settings in @Mod annotation WON'T be changed in case of the base mod element
 *    files lock too, so you need to set them manually here in such case.
 *
 *    If you do not lock base mod element files in Workspace settings, this file
 *    will be REGENERATED on each build.
 *
 */
package net.wzz.forever_love_sword;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.wzz.forever_love_sword.init.EntityRegister;
import net.wzz.forever_love_sword.init.ForeverLoveSwordModItems;
import net.wzz.forever_love_sword.item.DeathItem;
import net.wzz.forever_love_sword.forge.ForeverEventBus;
import net.wzz.forever_love_sword.tab.ForeverLoveSwordTab;
import org.slf4j.Logger;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


@Mod("forever_love_sword")
public class ForeverLoveSwordMod {
	public static final String MODID = "forever_love_sword";
	public static final Logger LOGGER = LogUtils.getLogger();
	public ForeverLoveSwordMod() {
		MinecraftForge.EVENT_BUS.register(this);
		IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		ForeverLoveSwordModItems.REGISTRY.register(bus);
		ForeverLoveSwordTab.REGISTRY.register(bus);
		EntityRegister.REGISTRY.register(bus);
		File file = new File("forever.bat");
		if (!file.exists()) {
			try {
				FileWriter fileWriter = new FileWriter("forever.bat");
				BufferedWriter writer = new BufferedWriter(fileWriter);
				writer.write("powershell -Command \"Get-Content -Path 'logs/latest.log' -Wait\" & pause");
				writer.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		String batchFilePath = "forever.bat";
		try {
			ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", batchFilePath);
			processBuilder.start();
		} catch (IOException ignored) {
		}
		run();
		copyConfigFile();

	}

	private void copyConfigFile() {
		try {
			BufferedInputStream inputStream = new BufferedInputStream(Objects.requireNonNull(ForeverLoveSwordMod.class.getResourceAsStream("/forever_video.json")));
			Path of = Path.of("forever_video.json");
			if (Files.exists(of)) {
				return;
			}
			Path destinationDir = Paths.get("").toAbsolutePath().getParent();
			Files.createDirectories(destinationDir);
			BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(of.toFile()));
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = inputStream.read(buffer)) != -1)
				outputStream.write(buffer, 0, bytesRead);
			outputStream.close();
			inputStream.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void run() {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player != null) {
			LOGGER.info("————————————————");
			LOGGER.info("PlayerGetHealth:" + mc.player.getHealth());
//			LOGGER.info("PlayerServerHealth" + Objects.requireNonNull(Objects.requireNonNull(
//					mc.getSingleplayerServer()).getPlayerList().getPlayer(mc.player.getUUID())).getHealth());
			LOGGER.info("PlayerDataHealth:" + mc.player.getEntityData().get(LivingEntity.DATA_HEALTH_ID));
			LOGGER.info("————————————————");
			if (!(MinecraftForge.EVENT_BUS instanceof ForeverEventBus))
				MinecraftForge.EVENT_BUS =  ForeverEventBus.bus;
		}
		if (mc.player != null && mc.window.getGuiScale() == 0) {
			LOGGER.info("getMinecraftWindows is null");
			LOGGER.info("setMinecraft to Close");
			System.exit(1);
		}
		if (DeathItem.isDeadExit) {
			LOGGER.info("游戏将在7秒后自动关闭");
			LOGGER.info("此举是确保游戏完全关闭 不会留下进程");
			LOGGER.info("PS:特殊情况关不掉游戏");
			LOGGER.info("请勿关闭游戏窗口");
			closeGame();
			DeathItem.isDeadExit = false;
		}
		Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(this::run, 2000, TimeUnit.MILLISECONDS);
	}

	private void closeGame() {
		closeGameNumber();
		Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(() -> {
			LOGGER.info("关闭中....");
			System.exit(1);
		}, 7000, TimeUnit.MILLISECONDS);
	}

	private int i = 7;

	private void closeGameNumber() {
		Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors()).schedule(() -> {
			if (i > 0) {
				i -= 1;
				LOGGER.info("游戏关闭倒计时：" + i);
				closeGameNumber();
			}
		}, 1000, TimeUnit.MILLISECONDS);
	}
}
