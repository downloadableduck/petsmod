/*
 * MIT License
 *
 * Copyright (c) 2026 downloadableduck
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package com.jeff.pets.client.autoupdate;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jeff.pets.client.Central;
import com.jeff.pets.client.autoupdate.impl.CustomClickEvent;
import com.jeff.pets.client.autoupdate.impl.PetsModToast;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;

import static com.jeff.pets.client.Central.CONFIG;

public class AutoUpdater {

    private static final HttpClient client = HttpClient.newHttpClient();
    public static Logger LOGGER = LoggerFactory.getLogger("Pets Mod Updater");

    public static void checkForAutoUpdate() {
        String loader = URLEncoder.encode("[\"" + getModloader() + "\"]", StandardCharsets.UTF_8);
        String gameVersion = URLEncoder.encode("[\"" + getMinecraftVersion() + "\"]", StandardCharsets.UTF_8);
        String url = String.format("https://api.modrinth.com/v2/project/pets-mod/version?loaders=%s&game_versions=%s&include_changelog=false", loader, gameVersion);
        LOGGER.info("The URI is: " + url);

        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).build();
        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept((string) -> {
                    JsonArray versions = JsonParser.parseString(string).getAsJsonArray();
                    JsonObject latest = versions.get(0).getAsJsonObject();
                    String build = latest.get("version_number").getAsString().split("-")[0];
                    String id = latest.get("id").getAsString();
                    if (isUpdateAvailable(build)) {
                        if (!build.equals(CONFIG.dismissedVersion)) {
                            CONFIG.hasNotifiedOfMostRecentUpdate = false;
                        }
                        if (!CONFIG.hasNotifiedOfMostRecentUpdate) {
                            Minecraft.getInstance().execute(() -> notifyPlayer(build, URI.create("https://cdn.modrinth.com/data/WwqTyEtB/versions/" + id + "/pets-mod-" + build + "-" + getMinecraftVersion() + "-" + getModloader().replace("neoforge", "neo") + ".jar?mr_download_reason=standalone"), URI.create("https://modrinth.com/mod/pets-mod/version/" + id)));
                            CONFIG.hasNotifiedOfMostRecentUpdate = true;
                        }
                    }
                }).exceptionally((throwable) -> {
                    LOGGER.info("Ping failed, {}", String.valueOf(throwable));
                    return null;
                });
    }

    public static String getPetsModVersion() {
        return Central.get().petsModBuild;
    }

    public static String getModloader() {
        return Central.get().loaderName;
    }

    public static String getMinecraftVersion() {
        return SharedConstants.getCurrentVersion().name();
    }

    public static Component getUpdateMessage(String build, URI downloadURI, URI versionURI) {
        MutableComponent message = Component.translatable("message.pets-mod.update-available", Component.literal(build).withStyle(ChatFormatting.GREEN));
        MutableComponent download = Component.translatable("message.pets-mod.auto-install").withStyle((s) ->
                s.withClickEvent(new CustomClickEvent(() -> downloadAndUpdate(build, downloadURI))).withHoverEvent(new HoverEvent.ShowText(Component.translatable("message.description.pets-mod.auto-install"))));
        MutableComponent view = Component.translatable("message.pets-mod.view").withStyle((s) -> s.withClickEvent(new ClickEvent.OpenUrl(versionURI)).withHoverEvent(new HoverEvent.ShowText(Component.translatable("message.description.pets-mod.view"))));
        MutableComponent dismiss = Component.translatable("message.pets-mod.dismiss").withStyle((s) -> s.withClickEvent(new CustomClickEvent(() -> {
            Objects.requireNonNull(Minecraft.getInstance().player).sendSystemMessage(Component.translatable("message.pets-mod.dismissed"));
            CONFIG.hasNotifiedOfMostRecentUpdate = true;
            CONFIG.dismissedVersion = build;
            Central.get().saveConfig();
        })).withHoverEvent(new HoverEvent.ShowText(Component.translatable("message.description.pets-mod.dismiss"))));
        return message.append(download).append(view).append(dismiss);
    }

    public static boolean isUpdateAvailable(String latestVersion) {
        return compare(latestVersion, getPetsModVersion()) > 0;
    }

    public static void notifyPlayer(String build, URI downloadURI, URI versionPage) {
        Objects.requireNonNull(Minecraft.getInstance().player).sendSystemMessage(getUpdateMessage(build, downloadURI, versionPage));
    }

    public static void downloadAndUpdate(String build, URI uri) {
        String fileName = "pets-mod-" + build + "-" + getMinecraftVersion() + "-" + getModloader().replace("neoforge", "neo") + ".jar";
        fileName = URLDecoder.decode(fileName, StandardCharsets.UTF_8);

        Path modsDir = Path.of(Minecraft.getInstance().gameDirectory.toPath().toAbsolutePath().toString(), "mods");
        Path path = modsDir.resolve(fileName);

        try (HttpClient client = HttpClient.newHttpClient()) {
            if (uri != null) {
                HttpRequest request = HttpRequest.newBuilder(uri).GET().build();

                try {
                    HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(path));
                    if (response.statusCode() == 200) {
                        LOGGER.info("Successfully downloaded update.");
                        successDownload();
                    } else {
                        failDownload(String.valueOf(response.statusCode()), String.valueOf(response.statusCode()));
                        path.toFile().delete();
                    }
                } catch (IOException | InterruptedException e) {
                    failDownload(e.toString(), e.getMessage());
                }
            } else {
                failDownload(Component.translatable("message.pets-mod.uri-null").toString(), Component.translatable("message.pets-mod.download-link-not-found").toString());
            }
        }
        LOGGER.info("uri:{}", uri);
    }

    public static int compare(String targetVersion, String modVersion) {
        String[] parts1 = targetVersion.split("\\.");
        String[] parts2 = modVersion.split("\\.");
        int length = Math.max(parts1.length, parts2.length);

        for (int i = 0; i < length; i++) {
            int p1 = i < parts1.length ? Integer.parseInt(parts1[i].replaceAll("\\D+", "")) : 0;
            int p2 = i < parts2.length ? Integer.parseInt(parts2[i].replaceAll("\\D+", "")) : 0;
            if (p1 != p2) {
                return Integer.compare(p1, p2);
            }
        }
        return 0;
    }

    protected static void failDownload(String reason, String description) {
        Component title = Component.translatable("message.pets-mod.download-failed");
        Component message = Component.literal(reason + ", " + description);
        Toast toast = new PetsModToast(SystemToast.SystemToastId.PERIODIC_NOTIFICATION, title, message);
        Minecraft.getInstance().gui.toastManager().addToast(toast);

    }

    protected static void successDownload() {
        Component title = Component.translatable("message.pets-mod.download-succeeded");
        Component message = Component.translatable("message.pets-mod.restart-game");
        Toast toast = new PetsModToast(SystemToast.SystemToastId.PERIODIC_NOTIFICATION, title, message);
        Minecraft.getInstance().gui.toastManager().addToast(toast);
    }

    private static void cleanUp() {
        File[] files = Minecraft.getInstance().gameDirectory.toPath().resolve("mods").toFile().listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.getName().startsWith("pets-mod") && !file.getName().equals(getThisJarName())) {
                    boolean deleted = file.delete();
                    if (!deleted) {
                        LOGGER.info("Failed to delete stale Pets Mod file {}!", file.getName());
                    }
                }
            }
        }
    }

    private static String getThisJarName() {
        try {
            return Path.of(AutoUpdater.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getFileName().toString();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public static void onInitializeClient() {
        cleanUp();
    }

    public static void onGameJoin() {
        if (CONFIG.notifyForUpdates) checkForAutoUpdate();
    }
}