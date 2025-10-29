package top.mrxiaom.sweet.deploypack.func;

import top.mrxiaom.sweet.deploypack.SweetDeployPack;

@SuppressWarnings({"unused"})
public abstract class AbstractPluginHolder extends top.mrxiaom.pluginbase.func.AbstractPluginHolder<SweetDeployPack> {
    public AbstractPluginHolder(SweetDeployPack plugin) {
        super(plugin);
    }

    public AbstractPluginHolder(SweetDeployPack plugin, boolean register) {
        super(plugin, register);
    }
}
